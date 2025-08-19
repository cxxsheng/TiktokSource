package X;

import Y.ACListenerS50S0100000_13;
import Y.ACallableS395S0100000_8;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.arch.Widget;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.videopublish.ImPublishShareCacheViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.videopublish.ImVideoPublishShareAdapter;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0MPN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MPN extends Widget implements InterfaceC1034680cvH {
    public final FragmentActivity b;
    public final LinearLayout c;
    public final String d;
    public final Callback<RelationPanelData> e;
    public final Intent f;
    public Button g;
    public ImageView h;
    public RecyclerView i;
    public ImVideoPublishShareAdapter j;
    public SharePanelViewModel k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public IMContact f1731m;
    public final ImPublishShareCacheViewModel n;

    @Override // X.InterfaceC1034680cvH
    public final void checkAndShare(boolean z, IMContact iMContact, int i) {
    }

    @Override // X.InterfaceC1034680cvH
    public final void onDefaultContactSelect(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.arch.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJ() {
        ImageView imageView = null;
        if (this.l) {
            ImageView imageView2 = this.h;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishVideoView");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(R.drawable.im_ic_selected_red);
            C394430FRu.LIZ(this.d, "sync_daily");
            return;
        }
        ImageView imageView3 = this.h;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishVideoView");
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(R.drawable.im_ic_member_unselected_light);
    }

    public final void LJFF() {
        String strLIZ;
        float f;
        Button button = this.g;
        SharePanelViewModel sharePanelViewModel = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
            button = null;
        }
        button.setVisibility(0);
        Button button2 = this.g;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
            button2 = null;
        }
        SharePanelViewModel sharePanelViewModel2 = this.k;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        if (sharePanelViewModel2.LIZJ().size() > 1) {
            strLIZ = C0FEA.LIZ(R.string.__res_0x7f1112fd);
        } else {
            strLIZ = C0FEA.LIZ(R.string.__res_0x7f114952);
        }
        button2.setText(strLIZ);
        Button button3 = this.g;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
            button3 = null;
        }
        SharePanelViewModel sharePanelViewModel3 = this.k;
        if (sharePanelViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sharePanelViewModel = sharePanelViewModel3;
        }
        if (sharePanelViewModel.LIZJ().size() <= 0 && !this.l) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        button3.setAlpha(f);
    }

    @Override // X.InterfaceC1034680cvH
    public final void onRemoveContact(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void sendSharePackage(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void showFastReplyFragment(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void onLoadComplete(List<IMContact> list) {
        Object next;
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(list, "list");
        SharePanelViewModel sharePanelViewModel = this.k;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        sharePanelViewModel.LIZJ().addAll(this.n.Yk1());
        boolean booleanExtra = this.f.getBooleanExtra("is_from_edit_page", false);
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                IMContact iMContact = (IMContact) next;
                if (booleanExtra) {
                    if ((iMContact instanceof IMUser) && ((IMUser) iMContact).getFollowStatus() == 2) {
                        break;
                    }
                } else if (((iMContact instanceof IMConversation) && Intrinsics.areEqual(((IMConversation) iMContact).getConversationId(), this.d)) || ((iMContact instanceof IMUser) && Intrinsics.areEqual(((IMUser) iMContact).getUid(), String.valueOf(C1754620veT.LJ(this.d))))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IMContact iMContactLIZIZ = (IMContact) next;
        if (iMContactLIZIZ != null || ((conversationLJII = C1723450uqC.LIZ().LJII(this.d)) != null && (iMContactLIZIZ = C1748520vUd.LIZIZ(conversationLJII, "ImVideoPublishShareWidget")) != null)) {
            this.f1731m = iMContactLIZIZ;
        } else {
            IMLog.i("ImVideoPublishShareWidget", "error happened,can not find contact data");
        }
        IMContact iMContact2 = this.f1731m;
        if (iMContact2 != null) {
            list.remove(iMContact2);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact3 = (IMContact) obj;
                if (!(iMContact3 instanceof IMUser) || ((IMUser) iMContact3).getFollowStatus() == 2) {
                    arrayList.add(obj);
                }
            }
            final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            mutableList.add(0, iMContact2);
            TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0MPO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImVideoPublishShareAdapter imVideoPublishShareAdapter = this.a.j;
                    if (imVideoPublishShareAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        imVideoPublishShareAdapter = null;
                    }
                    List<IMContact> list2 = mutableList;
                    if (list2 != null) {
                        imVideoPublishShareAdapter.getData().clear();
                        imVideoPublishShareAdapter.getData().addAll(list2);
                        imVideoPublishShareAdapter.getData().add(new FakeMoreIMContact());
                        imVideoPublishShareAdapter.notifyDataSetChanged();
                        return;
                    }
                    imVideoPublishShareAdapter.getClass();
                }
            });
        } else {
            IMLog.i("ImVideoPublishShareWidget", "error happened,updatePanelV1 curImContact is null");
        }
        LJFF();
    }

    public final void LIZLLL(Boolean bool, RelationPanelData relationPanelData) {
        boolean z;
        String str;
        Bundle extra;
        if (bool != null) {
            bool.booleanValue();
            if (relationPanelData != null && (extra = relationPanelData.getExtra()) != null) {
                extra.putBoolean("is_select_publish", bool.booleanValue());
            }
        }
        this.e.run(relationPanelData);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            SharePanelViewModel sharePanelViewModel = this.k;
            String stringExtra = null;
            if (sharePanelViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel = null;
            }
            if (!sharePanelViewModel.f10869m) {
                Intent intent = this.f;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("shoot_way");
                }
                String str2 = C1848800y6N.LIZ;
                if (!Intrinsics.areEqual(stringExtra, "sticker_shoot") && !Intrinsics.areEqual(stringExtra, "detail_page_sticker_shoot")) {
                    z = false;
                } else {
                    z = true;
                }
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (!z) {
                    stringExtra = "im_story";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("shoot_way", stringExtra);
                c1849320y7D.LJIL(1, "is_fast_shoot");
                String str3 = "";
                if (!z) {
                    str = "";
                } else {
                    str = "video_edit_page";
                }
                c1849320y7D.LJJIFFI("enter_from", str);
                if (z) {
                    str3 = "chat_sticker_shoot";
                }
                c1849320y7D.LJJIFFI("entrance", str3);
                C1866710yZG.LJFF("publish", c1849320y7D.builder());
            }
        }
    }

    @Override // X.InterfaceC1034680cvH
    public final boolean onContactSelect(IMContact contact, boolean z, int i) {
        C0MPN c0mpn;
        int i2;
        C1866260yYX iMSetting;
        SharePackage sharePackage;
        Intrinsics.checkNotNullParameter(contact, "contact");
        SharePanelViewModel sharePanelViewModel = null;
        if (contact instanceof FakeMoreIMContact) {
            c0mpn = this;
        } else {
            c0mpn = null;
        }
        if (c0mpn != null) {
            String stringExtra = this.f.getStringExtra("im_type");
            String stringExtra2 = this.f.getStringExtra("im_local_path");
            if (C1900090zR6.LJIILL(stringExtra2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(stringExtra2);
                stringExtra2 = StringBuilderCache.release(sb);
            }
            if (TextUtils.equals(stringExtra, "im_photo")) {
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType("pic");
                builder.LIZJ("enter_from", "ImVideoPublishShareWidget");
                builder.LIZLLL("key_just_choose", true);
                Bundle bundle = builder.LJIIJ;
                UrlModel urlModel = new UrlModel();
                urlModel.setUri(stringExtra2);
                bundle.putSerializable("video_cover", urlModel);
                sharePackage = new SharePackage(builder);
            } else {
                if (TextUtils.equals(stringExtra, "im_video")) {
                    SharePackage.Builder builder2 = new SharePackage.Builder();
                    builder2.itemType("story_video");
                    builder2.LIZJ("enter_from", "ImVideoPublishShareWidget");
                    builder2.LIZLLL("key_just_choose", true);
                    sharePackage = new SharePackage(builder2);
                }
                return false;
            }
            sharePackage.getExtras().putBoolean("is_sync_daily", this.l);
            sharePackage.getExtras().putString("entrance", this.f.getStringExtra("im_entrance"));
            sharePackage.getExtras().putString("content_source", this.f.getStringExtra("content_source"));
            sharePackage.getExtras().putString("shoot_way", this.f.getStringExtra("shoot_way"));
            sharePackage.getExtras().putString("enter_from", "ImVideoPublishShareWidget");
            sharePackage.getExtras().putString("content_type", this.f.getStringExtra("content_type"));
            SharePanelViewModel sharePanelViewModel2 = this.k;
            if (sharePanelViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel = sharePanelViewModel2;
            }
            Set<IMContact> setLIZJ = sharePanelViewModel.LIZJ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setLIZJ) {
                IMContact iMContact = (IMContact) obj;
                if (!(iMContact instanceof IMUser) || ((IMUser) iMContact).getFollowStatus() == 2) {
                    arrayList.add(obj);
                }
            }
            boolean booleanExtra = this.f.getBooleanExtra("is_from_edit_page", false);
            IMContact iMContact2 = this.f1731m;
            if (iMContact2 != null && !booleanExtra) {
                Intrinsics.checkNotNull(iMContact2);
                CollectionsKt__CollectionsKt.mutableListOf(iMContact2);
                return false;
            }
            new ArrayList();
            return false;
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (iMSetting = proxy.getIMSetting()) != null) {
            i2 = iMSetting.LIZIZ;
        } else {
            i2 = 10;
        }
        if (z) {
            SharePanelViewModel sharePanelViewModel3 = this.k;
            if (sharePanelViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel3 = null;
            }
            if (sharePanelViewModel3.LIZJ().size() >= i2) {
                SharePanelViewModel sharePanelViewModel4 = this.k;
                if (sharePanelViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    sharePanelViewModel4 = null;
                }
                if (!sharePanelViewModel4.LIZJ().contains(contact)) {
                    FragmentActivity fragmentActivity = this.b;
                    DmtToast.makeNeutralToast(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f114beb, Integer.valueOf(i2))).show();
                    return false;
                }
            }
            SharePanelViewModel sharePanelViewModel5 = this.k;
            if (sharePanelViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel5 = null;
            }
            if (!sharePanelViewModel5.LIZJ().contains(contact)) {
                SharePanelViewModel sharePanelViewModel6 = this.k;
                if (sharePanelViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    sharePanelViewModel = sharePanelViewModel6;
                }
                sharePanelViewModel.LIZJ().add(contact);
                Task.call(new ACallableS395S0100000_8(CollectionsKt__CollectionsKt.mutableListOf(contact), 5), ImThreadManager.LIZ());
            }
        } else {
            SharePanelViewModel sharePanelViewModel7 = this.k;
            if (sharePanelViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel = sharePanelViewModel7;
            }
            sharePanelViewModel.LIZJ().remove(contact);
        }
        LJFF();
        return true;
    }

    public C0MPN(FragmentActivity fragmentActivity, LinearLayout rootLayout, String str, Callback<RelationPanelData> callback, Intent intent) {
        float f;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.b = fragmentActivity;
        this.c = rootLayout;
        this.d = str;
        this.e = callback;
        this.f = intent;
        ImPublishShareCacheViewModel imPublishShareCacheViewModel = (ImPublishShareCacheViewModel) ViewModelProviders.of(fragmentActivity).get(ImPublishShareCacheViewModel.class);
        this.n = imPublishShareCacheViewModel;
        SharePanelViewModel sharePanelViewModel = new SharePanelViewModel(null, "ImVideoPublishShareWidget-initViewModel");
        sharePanelViewModel.f10869m = intent.getBooleanExtra("is_from_edit_page", false);
        sharePanelViewModel.n = intent.getStringExtra("content_source");
        sharePanelViewModel.o = intent.getStringExtra("creation_id");
        this.k = sharePanelViewModel;
        LifecycleRegistry lifecycleRegistry = getLifecycleRegistry();
        SharePanelViewModel sharePanelViewModel2 = this.k;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        lifecycleRegistry.addObserver(sharePanelViewModel2);
        SharePanelViewModel sharePanelViewModel3 = this.k;
        if (sharePanelViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel3 = null;
        }
        sharePanelViewModel3.d = this;
        SharePanelViewModel sharePanelViewModel4 = this.k;
        if (sharePanelViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel4 = null;
        }
        sharePanelViewModel4.LJFF();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id._4h__res_0x7f0ac5f6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.le3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.lex);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SharePanelViewModel sharePanelViewModel5 = this.k;
        if (sharePanelViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel5 = null;
        }
        this.j = new ImVideoPublishShareAdapter(sharePanelViewModel5);
        RecyclerView recyclerView = this.i;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        ImVideoPublishShareAdapter imVideoPublishShareAdapter = this.j;
        if (imVideoPublishShareAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            imVideoPublishShareAdapter = null;
        }
        recyclerView.setAdapter(imVideoPublishShareAdapter);
        RecyclerView recyclerView2 = this.i;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(rootLayout.getContext(), 1, false));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id._4h7_res_0x7f0ac5f2);
        String stringExtra = intent.getStringExtra("im_type");
        boolean booleanExtra = intent.getBooleanExtra("is_show_daily", false);
        if (TextUtils.equals(stringExtra, "im_video") && !booleanExtra) {
            this.l = imPublishShareCacheViewModel.b;
            LJ();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS50S0100000_13(this, 193));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        }
        Button button = this.g;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
            button = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS50S0100000_13(this, 194));
        Button button2 = this.g;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
        } else {
            SharePanelViewModel sharePanelViewModel6 = this.k;
            if (sharePanelViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel6 = null;
            }
            if (sharePanelViewModel6.LIZJ().size() <= 0 && !this.l) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            button2.setAlpha(f);
        }
        C394430FRu.LIZ(str, null);
        Task.call(new ACallableS395S0100000_8(CollectionsKt___CollectionsKt.toMutableList((Collection) imPublishShareCacheViewModel.Yk1()), 5), ImThreadManager.LIZ());
    }
}
