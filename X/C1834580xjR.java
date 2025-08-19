package X;

import Y.ACListenerS45S0100000_8;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImGroupAvatarOptimize;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0xjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1834580xjR extends IMBaseFragment implements WeakHandler.IHandler, InterfaceC2201251Aym {
    public static final /* synthetic */ int v = 0;
    public ImTextTitleBar g;
    public AvatarImageView h;
    public DuxTextView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f3802m;
    public View n;
    public DuxTextView o;
    public DuxTextView p;
    public ImageView q;
    public ImageView r;
    public InterfaceC1833140xh7 s;

    /* renamed from: t, reason: collision with root package name */
    public ConversationModelImpl f3803t;
    public String u;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "GroupInformationFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1819;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupInformationFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupInformationFragment";
    }

    @Override // X.InterfaceC2201251Aym
    public final void onUploadAvatar() {
    }

    public C1834580xjR() {
        super(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, X.InterfaceC1834940xk1
    public final boolean jN() {
        onBackPressed();
        return true;
    }

    public final Conversation getConversation() {
        return C1723450uqC.LIZ().LJII(getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void onBackPressed() {
        C06SA c06sa = this.e;
        if (c06sa != null) {
            c06sa.x(-9999, null);
        }
    }

    public final String getConversationId() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("conversation_id")) == null) {
            return "";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        InterfaceC1850430y90 profile = PlatformAbility.LIZIZ.getProfile();
        FragmentActivity activity = getActivity();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "GroupInformationFragment_initParams");
        this.s = profile.LJFF(activity, this, weakHandler, this);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ConversationModelImpl conversationModelImpl = this.f3803t;
        if (conversationModelImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationModel");
            conversationModelImpl = null;
        }
        conversationModelImpl.LJIIL();
    }

    public final void zV() {
        ConversationCoreInfo coreInfo;
        String strLIZ;
        String name;
        Conversation conversation = getConversation();
        if (conversation != null) {
            if (ConversationExtKt.LLLFF(conversation) || (coreInfo = conversation.getCoreInfo()) == null || (strLIZ = coreInfo.getIcon()) == null) {
                C1838770xqC.LIZ.getClass();
                strLIZ = C1835430xko.LIZ(conversation);
            }
            String desc = null;
            if (!Intrinsics.areEqual(strLIZ, this.u)) {
                this.u = strLIZ;
                ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
                AvatarImageView avatarImageView = this.h;
                if (avatarImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatar");
                    avatarImageView = null;
                }
                boolean zLIZ = ABImGroupAvatarOptimize.LIZ();
                imFrescoHelper.getClass();
                ImFrescoHelper.LJIIIIZZ(conversation, avatarImageView, "GroupInformationFragment", zLIZ);
            }
            DuxTextView duxTextView = this.o;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupName");
                duxTextView = null;
            }
            if (ConversationExtKt.LLLFFI(conversation)) {
                name = "";
            } else {
                ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
                if (coreInfo2 != null) {
                    name = coreInfo2.getName();
                } else {
                    name = null;
                }
            }
            duxTextView.setText(name);
            DuxTextView duxTextView2 = this.p;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupDes");
                duxTextView2 = null;
            }
            ConversationCoreInfo coreInfo3 = conversation.getCoreInfo();
            if (coreInfo3 != null) {
                desc = coreInfo3.getDesc();
            }
            duxTextView2.setText(desc);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        String string;
        Bundle arguments;
        View viewRequireView = requireView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ImTextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.hzz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.da2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.dbk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.dba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.dbi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f3802m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.da__res_0x7f0a1a08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.dbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.o = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.da_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.m4l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.m4i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.r = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        ImTextTitleBar imTextTitleBar = this.g;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString(MiPushMessage.KEY_TITLE)) == null) {
            string = viewRequireView.getContext().getString(R.string.__res_0x7f114115);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        imTextTitleBar.setTitle(string);
        Conversation conversation = getConversation();
        if (conversation == null) {
            AvatarImageView avatarImageView = this.h;
            if (avatarImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatar");
                avatarImageView = null;
            }
            ViewExtensionsKt.makeGone(avatarImageView);
            DuxTextView duxTextView = this.j;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changeAvatarTv");
                duxTextView = null;
            }
            ViewExtensionsKt.makeGone(duxTextView);
            View view = this.k;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupNameTitleLayout");
                view = null;
            }
            ViewExtensionsKt.makeGone(view);
            View view2 = this.f3802m;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupNameLayout");
                view2 = null;
            }
            ViewExtensionsKt.makeGone(view2);
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupDesTitleLayout");
                view3 = null;
            }
            ViewExtensionsKt.makeGone(view3);
            View view4 = this.n;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupDesLayout");
                view4 = null;
            }
            ViewExtensionsKt.makeGone(view4);
        } else {
            if (!GroupConfigsManager.LJII(conversation)) {
                AvatarImageView avatarImageView2 = this.h;
                if (avatarImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatar");
                    avatarImageView2 = null;
                }
                ViewExtensionsKt.makeGone(avatarImageView2);
                DuxTextView duxTextView2 = this.j;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("changeAvatarTv");
                    duxTextView2 = null;
                }
                ViewExtensionsKt.makeGone(duxTextView2);
            } else {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (!GroupConfigsManager.LJJLIIIJL(conversation) || !GroupConfigsManager.LIZ(conversation)) {
                    DuxTextView duxTextView3 = this.j;
                    if (duxTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("changeAvatarTv");
                        duxTextView3 = null;
                    }
                    ViewExtensionsKt.makeGone(duxTextView3);
                    View view5 = this.k;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editGroupNameTitleLayout");
                        view5 = null;
                    }
                    IMViewExtKt.setTopMargin(view5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
            if (!C1858640yMF.LJFF) {
                DuxTextView duxTextView4 = this.j;
                if (duxTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("changeAvatarTv");
                    duxTextView4 = null;
                }
                ViewExtensionsKt.makeGone(duxTextView4);
            }
            GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
            if (!GroupConfigsManager.LJIIJJI(conversation)) {
                View view6 = this.k;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupNameTitleLayout");
                    view6 = null;
                }
                ViewExtensionsKt.makeGone(view6);
                View view7 = this.f3802m;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupNameLayout");
                    view7 = null;
                }
                ViewExtensionsKt.makeGone(view7);
            } else if (!GroupConfigsManager.LJJJZ(conversation) || !GroupConfigsManager.LIZ(conversation)) {
                ImageView imageView = this.q;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupNameEnter");
                    imageView = null;
                }
                ViewExtensionsKt.makeGone(imageView);
            }
            if (!GroupConfigsManager.LLD(conversation) || ((arguments = getArguments()) != null && arguments.getBoolean("is_group_info_split"))) {
                View view8 = this.l;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupDesTitleLayout");
                    view8 = null;
                }
                ViewExtensionsKt.makeGone(view8);
                View view9 = this.n;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupDesLayout");
                    view9 = null;
                }
                ViewExtensionsKt.makeGone(view9);
            } else if (!GroupConfigsManager.LJJLJ(conversation)) {
                ImageView imageView2 = this.r;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupDesEnter");
                    imageView2 = null;
                }
                ViewExtensionsKt.makeGone(imageView2);
                DuxTextView duxTextView5 = this.p;
                if (duxTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupDes");
                    duxTextView5 = null;
                }
                duxTextView5.setSingleLine(false);
            }
        }
        zV();
        if (ImSafeGroupBigFontSetting.LIZ()) {
            ImTextTitleBar imTextTitleBar2 = this.g;
            if (imTextTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar2 = null;
            }
            C398280Fcl.LIZ(imTextTitleBar2);
            AvatarImageView avatarImageView3 = this.h;
            if (avatarImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatar");
                avatarImageView3 = null;
            }
            IMViewExtKt.setTopMargin(avatarImageView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DuxTextView duxTextView6 = this.j;
            if (duxTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changeAvatarTv");
                duxTextView6 = null;
            }
            IMViewExtKt.setTopMargin(duxTextView6, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View view10 = this.k;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupNameTitleLayout");
                view10 = null;
            }
            UnitExtensionKt.setMargins(view10, UExKt.LIZIZ(32), UExKt.LIZIZ(60), 0, 0);
            View view11 = this.f3802m;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupNameLayout");
                view11 = null;
            }
            UnitExtensionKt.setMargins(view11, UExKt.LIZIZ(16), UExKt.LIZIZ(8), UExKt.LIZIZ(16), 0);
            View view12 = this.f3802m;
            if (view12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupNameLayout");
                view12 = null;
            }
            view12.setPadding(UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16));
            View view13 = this.l;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupDesTitleLayout");
                view13 = null;
            }
            UnitExtensionKt.setMargins(view13, UExKt.LIZIZ(32), UExKt.LIZIZ(20), 0, 0);
            View view14 = this.n;
            if (view14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupDesLayout");
                view14 = null;
            }
            UnitExtensionKt.setMargins(view14, UExKt.LIZIZ(16), UExKt.LIZIZ(8), UExKt.LIZIZ(16), 0);
            View view15 = this.n;
            if (view15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupDesLayout");
                view15 = null;
            }
            view15.setPadding(UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16));
            DuxTextView duxTextView7 = this.o;
            if (duxTextView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupName");
                duxTextView7 = null;
            }
            IMViewExtKt.LJIIIIZZ(duxTextView7, UExKt.LIZIZ(12));
            DuxTextView duxTextView8 = this.p;
            if (duxTextView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupDes");
                duxTextView8 = null;
            }
            IMViewExtKt.LJIIIIZZ(duxTextView8, UExKt.LIZIZ(12));
        }
        ImTextTitleBar imTextTitleBar3 = this.g;
        if (imTextTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar3 = null;
        }
        imTextTitleBar3.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xjU
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                FragmentActivity activity = this.LIZ.getActivity();
                DuxTextView duxTextView9 = this.LIZ.o;
                ImTextTitleBar imTextTitleBar4 = null;
                if (duxTextView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupName");
                    duxTextView9 = null;
                }
                C1749930vWu.LIZJ(activity, duxTextView9);
                FragmentActivity activity2 = this.LIZ.getActivity();
                DuxTextView duxTextView10 = this.LIZ.p;
                if (duxTextView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupDes");
                    duxTextView10 = null;
                }
                C1749930vWu.LIZJ(activity2, duxTextView10);
                ImTextTitleBar imTextTitleBar5 = this.LIZ.g;
                if (imTextTitleBar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                } else {
                    imTextTitleBar4 = imTextTitleBar5;
                }
                final C1834580xjR c1834580xjR = this.LIZ;
                TimonTransmit.android_view_View_postDelayed(imTextTitleBar4, new Runnable() { // from class: X.0xjW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1834580xjR.onBackPressed();
                    }
                }, 200L);
            }
        });
        View view16 = this.f3802m;
        if (view16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editGroupNameLayout");
            view16 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view16, new ACListenerS45S0100000_8(this, 41));
        View view17 = this.n;
        if (view17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editGroupDesLayout");
            view17 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view17, new ACListenerS45S0100000_8(this, 42));
        AvatarImageView avatarImageView4 = this.h;
        if (avatarImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatar");
            avatarImageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView4, new ACListenerS45S0100000_8(this, 43));
        DuxTextView duxTextView9 = this.j;
        if (duxTextView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeAvatarTv");
            duxTextView9 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView9, new ACListenerS45S0100000_8(this, 44));
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(getConversationId());
        this.f3803t = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(new InterfaceC1710110uUg() { // from class: X.0xjV
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation2) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation2, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation2) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation2) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation2) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation2);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation2, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation2, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation2, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation2, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation2, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation2, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation2, int i) {
                this.a.zV();
            }
        });
    }

    @Override // X.InterfaceC2201251Aym
    public final void onChooseAvatar(String str) {
        Conversation conversation = getConversation();
        if (conversation == null) {
            return;
        }
        ChatProfileLogger.LIZ(conversation, "album", "");
        C1848800y6N.LJLILLLLZI(ConversationExtKt.LJJJI(conversation), ConversationExtKt.LJJJJ(conversation), conversation.getConversationId());
        InterfaceC1833140xh7 interfaceC1833140xh7 = null;
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
            C06SA c06sa = this.e;
            if (c06sa != null) {
                c06sa.x(-9999, null);
                return;
            }
            return;
        }
        InterfaceC1833140xh7 interfaceC1833140xh72 = this.s;
        if (interfaceC1833140xh72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarHelper");
        } else {
            interfaceC1833140xh7 = interfaceC1833140xh72;
        }
        interfaceC1833140xh7.LJJIII(str);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String str;
        if (message == null) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            Throwable th = (Throwable) obj;
            IMLog2.LIZLLL(IMModuleTag.GROUP_SETTING, "GroupInformationFragment onAvatarUploadFailed", th);
            C1745020vOz.LJII(getContext(), R.string.__res_0x7f114233, 0, 12);
            C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
            c205096157b.LJJIIZ("type", "upload_fail");
            c205096157b.LJJIIZ("errorMsg", th.toString());
            ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b.LJJIIZI(), null, null);
            return;
        }
        if (!(obj instanceof AvatarUri)) {
            return;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
        AvatarUri avatarUri = (AvatarUri) obj;
        if (C1748690vUu.LIZIZ(avatarUri.getUrlList())) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GroupInformationFragment update avatar success: ");
            sb.append(avatarUri.getUrlList());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            final Conversation conversation = getConversation();
            if (conversation == null) {
                return;
            }
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            List<String> urlList = avatarUri.getUrlList();
            if (urlList != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xjS
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateConvForAvatar failed: ");
                    sb2.append(iMError);
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    C398470Fd4.LIZJ(this.a.getContext(), iMError, true);
                    C205096157b c205096157b2 = (C205096157b) C1866710yZG.LIZJ();
                    c205096157b2.LJJIIZ("type", "update_fail");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateConvForAvatar error: ");
                    sb3.append(iMError);
                    c205096157b2.LJJIIZ("errorMsg", StringBuilderCache.release(sb3));
                    ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b2.LJJIIZI(), null, null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(Conversation conversation2, IMError iMError) {
                    String conversationId;
                    Conversation conversation3 = conversation2;
                    IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "updateConvForAvatar success", null);
                    C1833190xhC.LIZ(this.a.getContext(), iMError);
                    String value = RefreshFrom.CHANGE_AVATAR.getValue();
                    if (conversation3 != null) {
                        conversationId = conversation3.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                    C1848800y6N.LJIILJJIL(null, ConversationExtKt.LJJJI(conversation), ConversationExtKt.LJJJJ(conversation), conversation.getConversationId(), null);
                }
            };
            c1835430xko.getClass();
            C1835430xko.LIZJ(conversation, str, null, iRequestListener2);
            return;
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "GroupInformationFragment update avatar success but urlList is null or empty");
        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
        C205096157b c205096157b2 = (C205096157b) C1866710yZG.LIZJ();
        c205096157b2.LJJIIZ("type", "null or empty");
        c205096157b2.LJJIIZ("errorMsg", "urlList is null or empty");
        ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b2.LJJIIZI(), null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupInformationFragment, onActivityResult  ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1833140xh7 interfaceC1833140xh7 = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        InterfaceC1833140xh7 interfaceC1833140xh72 = this.s;
        if (interfaceC1833140xh72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarHelper");
        } else {
            interfaceC1833140xh7 = interfaceC1833140xh72;
        }
        interfaceC1833140xh7.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
