package Y;

import X.C0LMC;
import X.C0LML;
import X.C0LO7;
import X.C0M5T;
import X.C0M5U;
import X.C0M99;
import X.C0MRZ;
import X.C1351240l9r;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C1865690yXc;
import X.C23435090c;
import X.C546670LPi;
import X.C547910LUc;
import X.C549360LZr;
import X.C550240LbH;
import X.C553640Lgl;
import X.C554280Lhn;
import X.C554330Lhs;
import X.C554340Lht;
import X.C554370Lhw;
import X.C554400Lhz;
import X.C554410Li0;
import X.C554420Li1;
import X.C554890Lim;
import X.C555090Lj6;
import X.C558270LoE;
import X.C558280LoF;
import X.C564810Lym;
import X.C565170LzM;
import X.C566920M5f;
import X.InterfaceC2264641Ddj;
import X.InterfaceC2287851Ea4;
import X.InterfaceC577380Mdx;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.common.utils.UExKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.CommonDetailLoadLatestOptConfig;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgNotifyBugfixSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.experiment.IMFixRecallMsgTwiceAtSetting;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoPlayCloseIconExperiment;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.service.PadAutoplayIconServiceImpl;
import com.ss.android.ugc.aweme.sharebutton.ShareDairyButtonBottomView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterSidebarRefresh;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragment;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class AObjectS70S0200000_13 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        C0M99 c0m99;
        Pair pair = (Pair) obj;
        if (pair != null && (c0m99 = (C0M99) pair.getFirst()) != null) {
            BaseMediaSelectListView baseMediaSelectListView = (BaseMediaSelectListView) aObjectS70S0200000_13.l0;
            LiveData liveData = (LiveData) aObjectS70S0200000_13.l1;
            if (Intrinsics.areEqual(c0m99.LIZ(), baseMediaSelectListView.LJIIJ)) {
                liveData.removeObserver(aObjectS70S0200000_13);
                baseMediaSelectListView.LJIJ();
            }
        }
    }

    public static final void onChanged$2(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doLoadMore  result ");
        sb.append(obj);
        C546670LPi.LIZIZ("DPPDataSource", StringBuilderCache.release(sb));
        Continuation continuation = (Continuation) aObjectS70S0200000_13.l0;
        if (obj == null) {
            obj = CollectionsKt__CollectionsKt.emptyList();
        }
        Result.m1866constructorimpl(obj);
        continuation.resumeWith(obj);
        QArchLiveData qArchLiveData = (QArchLiveData) aObjectS70S0200000_13.l1;
        if (qArchLiveData != null) {
            qArchLiveData.removeObserver(aObjectS70S0200000_13);
        }
    }

    public static final void onChanged$3(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        ((DPPDataSource) aObjectS70S0200000_13.l0).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRefresh  result ");
        sb.append(obj);
        C546670LPi.LIZIZ("DPPDataSource", StringBuilderCache.release(sb));
        Continuation continuation = (Continuation) aObjectS70S0200000_13.l1;
        if (obj == null) {
            obj = CollectionsKt__CollectionsKt.emptyList();
        }
        Result.m1866constructorimpl(obj);
        continuation.resumeWith(obj);
    }

    public static final void onChanged$9(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        String aid;
        C549360LZr c549360LZr = (C549360LZr) aObjectS70S0200000_13.l0;
        ((C555090Lj6) aObjectS70S0200000_13.l1).z.getClass();
        Aweme aweme = ((C549360LZr) aObjectS70S0200000_13.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c549360LZr.setSelected(Intrinsics.areEqual((Object) null, aid));
    }

    public static final void onChanged$10(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        int[] iArr = new int[2];
        View view = ((ShareDairyButtonBottomView) aObjectS70S0200000_13.l0).s;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        int i = 0;
        ((C547910LUc) aObjectS70S0200000_13.l1).l = iArr[0];
        ShareDairyButtonBottomView shareDairyButtonBottomView = (ShareDairyButtonBottomView) aObjectS70S0200000_13.l0;
        if (shareDairyButtonBottomView.q && shareDairyButtonBottomView.LJIILL().getVisibility() == 0) {
            i = 218;
        } else if (((ShareDairyButtonBottomView) aObjectS70S0200000_13.l0).LJIILL().getVisibility() == 0) {
            i = 137;
        }
        ((ShareDairyButtonBottomView) aObjectS70S0200000_13.l0).i.W6(i);
    }

    public static final void onChanged$13(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        RelativeLayout relativeLayout;
        CleanModeCommand command = (CleanModeCommand) obj;
        Intrinsics.checkNotNullParameter(command, "command");
        int i = 0;
        if ((command.LJII & 32) == 32 && (relativeLayout = (RelativeLayout) aObjectS70S0200000_13.l0) != null && relativeLayout.getWidth() > 0 && ((RelativeLayout) aObjectS70S0200000_13.l0).getHeight() > 0 && !PadAutoPlayCloseIconExperiment.LIZ()) {
            if (command.LIZ) {
                ((PadAutoplayIconServiceImpl) aObjectS70S0200000_13.l1).LIZJ(false);
                i = 8;
            } else {
                ((PadAutoplayIconServiceImpl) aObjectS70S0200000_13.l1).LIZJ(true);
            }
            ((RelativeLayout) aObjectS70S0200000_13.l0).setVisibility(i);
        }
    }

    public static final void onChanged$4(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openShareC2CRedPacket failed: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C0MRZ.LIZIZ("RedPacketOpenUtils", StringBuilderCache.release(sb));
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (FragmentActivity) aObjectS70S0200000_13.l0, C23435090c.LIZJ(R.string.__res_0x7f1147ba), null, null, 0, false, null, false, 252, null);
        ((Function1) aObjectS70S0200000_13.l1).invoke("promotionPreConsult fail");
    }

    public static final void onChanged$5(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        Message message = (Message) obj;
        if (message != null) {
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            long refMsgId = message.getRefMsgId();
            ((InterfaceC577380Mdx) aObjectS70S0200000_13.l0).LJI();
            InterfaceC577380Mdx interfaceC577380Mdx = (InterfaceC577380Mdx) aObjectS70S0200000_13.l0;
            String content = message.getContent();
            message.getExt();
            interfaceC577380Mdx.LJIIIIZZ(content);
            ((InterfaceC577380Mdx) aObjectS70S0200000_13.l0).LJIILL();
            ((InterfaceC577380Mdx) aObjectS70S0200000_13.l0).requireEditFocus();
            if (refMsgId > 0) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                final InterfaceC577380Mdx interfaceC577380Mdx2 = (InterfaceC577380Mdx) aObjectS70S0200000_13.l0;
                final LifecycleOwner lifecycleOwner = (LifecycleOwner) aObjectS70S0200000_13.l1;
                messageOperatorImplLIZ.LJFF(refMsgId, conversationLJII, new IRequestListener<Message>() { // from class: X.0Mdy
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        Message message3 = message2;
                        if (!((Boolean) IMFixRecallMsgTwiceAtSetting.LIZ.getValue()).booleanValue() && message3 != null && !message3.isRecalled()) {
                            interfaceC577380Mdx2.onReferenceMsg(message3, null);
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                        Gson gson = C577410Me0.LIZ;
                        C1745020vOz.LJII((Context) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, lifecycleOwner2), new TypeToken<Context>() { // from class: X.0Mdz
                        }.getType()), R.string.__res_0x7f114846, 0, 12);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RefMsg Detail Error ");
                        sb.append(error);
                        IMLog.e("RecallTextRewriteViewModel", StringBuilderCache.release(sb));
                    }
                });
            }
        }
    }

    public static final void onChanged$6(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        C0M5U c0m5u;
        MediaAlbum2 mediaAlbum2 = (MediaAlbum2) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectedAlbum start ");
        sb.append(mediaAlbum2.LIZ((MediaChooseActivity) aObjectS70S0200000_13.l0));
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy = (MediaChooseActivity.MediaChooseOptProxy) aObjectS70S0200000_13.l1;
        Intrinsics.checkNotNull(mediaAlbum2);
        TextView textView = mediaChooseOptProxy.i;
        if (textView != null) {
            textView.setText(mediaAlbum2.LIZ(mediaChooseOptProxy.s));
        }
        if (ImAlbumRefactorExp.LIZ()) {
            ((MediaChooseActivity.MediaChooseOptProxy) aObjectS70S0200000_13.l1).LJIIJ();
        }
        C0M5T c0m5t = ((MediaChooseActivity.MediaChooseOptProxy) aObjectS70S0200000_13.l1).c;
        if (c0m5t != null && (c0m5u = c0m5t.LIZ) != null) {
            c0m5u.LJI(mediaAlbum2, 2);
        }
    }

    public static final void onChanged$1(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        boolean z;
        final DmtEditText dmtEditTextBu;
        C0LML c0lmlLLLLILI;
        Integer num = (Integer) obj;
        C0LMC c0lmcR2 = ((C550240LbH) aObjectS70S0200000_13.l0).LIZ.r2();
        if (c0lmcR2 != null) {
            C547910LUc c547910LUc = (C547910LUc) aObjectS70S0200000_13.l1;
            final C550240LbH c550240LbH = (C550240LbH) aObjectS70S0200000_13.l0;
            if (num.intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            C0LML c0lmlLLLLILI2 = c0lmcR2.LLLLILI();
            if (c0lmlLLLLILI2 != null) {
                c0lmlLLLLILI2.ON(z);
            }
            if (z) {
                AhaUtil.Companion.getClass();
                Context context = c0lmcR2.getContext();
                if (context == null) {
                    context = AppContextManager.INSTANCE.getApplicationContext();
                }
                int iMax = Math.max(C553640Lgl.LIZIZ(context) - C1865690yXc.LIZ(num.intValue()), C1865690yXc.LIZ(100.0f));
                C0LML c0lmlLLLLILI3 = c0lmcR2.LLLLILI();
                if (c0lmlLLLLILI3 != null) {
                    c0lmlLLLLILI3.UQ(iMax, z);
                }
                if (c547910LUc.l > 0 && c550240LbH.LJI) {
                    C0LMC c0lmcR22 = c550240LbH.LIZ.r2();
                    if (c0lmcR22 != null && (c0lmlLLLLILI = c0lmcR22.LLLLILI()) != null) {
                        dmtEditTextBu = c0lmlLLLLILI.bu();
                    } else {
                        dmtEditTextBu = null;
                    }
                    int[] iArr = new int[2];
                    if (dmtEditTextBu != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(dmtEditTextBu, iArr);
                        TimonTransmit.android_view_View_post(dmtEditTextBu, new Runnable() { // from class: com.ss.android.ugc.aweme.feed.bottombar.operation.CommentInputOperation$changeMarginEnd$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DmtEditText dmtEditText = dmtEditTextBu;
                                OneShotPreDrawListener.Companion.add(dmtEditText, new ALambdaS287S0300000_13(dmtEditText, c550240LbH, dmtEditText, 7));
                            }
                        });
                    }
                }
            }
        }
    }

    public static final void onChanged$11(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        MutableLiveData mutableLiveData;
        CopyOnWriteArrayList<E> copyOnWriteArrayList;
        WatchLaterListFragment watchLaterListFragment;
        DmtStatusView dmtStatusViewLJIIJJI;
        C2Feed c2FeedUV;
        InterfaceC2287851Ea4 refreshFooter;
        View view;
        C564810Lym c564810Lym = (C564810Lym) obj;
        if (((C565170LzM) aObjectS70S0200000_13.l0).LIZJ && (c2FeedUV = ((WatchLaterListFragmentDelegateJX) aObjectS70S0200000_13.l1).uV()) != null) {
            DmtStatusView dmtStatusViewLJIIJJI2 = c2FeedUV.LJIIJJI();
            if (dmtStatusViewLJIIJJI2 != null) {
                dmtStatusViewLJIIJJI2.reset();
            }
            SmartRefreshLayout smartRefreshLayout = c2FeedUV.f;
            if (smartRefreshLayout != null && (refreshFooter = smartRefreshLayout.getRefreshFooter()) != null && (view = refreshFooter.getView()) != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            final RecyclerView recyclerView = c2FeedUV.getRecyclerView();
            if (recyclerView != null) {
                final WatchLaterListFragmentDelegateJX watchLaterListFragmentDelegateJX = (WatchLaterListFragmentDelegateJX) aObjectS70S0200000_13.l1;
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0LzL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (recyclerView.getTranslationY() <= 0.0f) {
                            WatchLaterListFragmentDelegateJX watchLaterListFragmentDelegateJX2 = watchLaterListFragmentDelegateJX;
                            watchLaterListFragmentDelegateJX2.getClass();
                            if (!WatchLaterSidebarRefresh.LIZ()) {
                                watchLaterListFragmentDelegateJX2.xV(false);
                            } else if (watchLaterListFragmentDelegateJX2.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && watchLaterListFragmentDelegateJX2.k) {
                                watchLaterListFragmentDelegateJX2.xV(false);
                            } else {
                                watchLaterListFragmentDelegateJX2.s = true;
                            }
                        }
                    }
                });
            }
        }
        if (c564810Lym != null && (copyOnWriteArrayList = c564810Lym.LIZIZ) != 0 && copyOnWriteArrayList.isEmpty()) {
            Fragment fragmentVV = ((WatchLaterListFragmentDelegateJX) aObjectS70S0200000_13.l1).vV();
            if ((fragmentVV instanceof WatchLaterListFragment) && (watchLaterListFragment = (WatchLaterListFragment) fragmentVV) != null && watchLaterListFragment.B >= 1) {
                C2Feed c2FeedUV2 = ((WatchLaterListFragmentDelegateJX) aObjectS70S0200000_13.l1).uV();
                if (c2FeedUV2 != null && (dmtStatusViewLJIIJJI = c2FeedUV2.LJIIJJI()) != null) {
                    dmtStatusViewLJIIJJI.showError3();
                }
                DuxTextView duxTextView = ((WatchLaterListFragmentDelegateJX) aObjectS70S0200000_13.l1).j;
                if (duxTextView != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView);
                }
            }
        }
        WatchLaterDataFlow watchLaterDataFlow = ((WatchLaterListFragmentDelegateJX) aObjectS70S0200000_13.l1).getShareVM().a;
        if (watchLaterDataFlow != null && (mutableLiveData = watchLaterDataFlow.b) != null) {
            mutableLiveData.removeObserver(aObjectS70S0200000_13);
        }
    }

    public static final void onChanged$7(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        int i;
        if (((MediaChooseActivity) aObjectS70S0200000_13.l0).isViewValid()) {
            List<MediaModel> value = ((MediaChooseActivity.MediaChooseOptProxy) aObjectS70S0200000_13.l1).LJ().ul1().getValue();
            if (value != null && !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                boolean z = true;
                while (it.hasNext()) {
                    if (((MediaModel) it.next()).isGif()) {
                        z = false;
                    }
                }
                MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy = (MediaChooseActivity.MediaChooseOptProxy) aObjectS70S0200000_13.l1;
                Drawable drawable = ContextCompat.getDrawable(mediaChooseOptProxy.s, R.drawable.im_ic_s_s_pensketch);
                int i2 = R.color.TextPrimary;
                if (drawable != null) {
                    MediaChooseActivity mediaChooseActivity = mediaChooseOptProxy.s;
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    if (z) {
                        i = R.color.TextPrimary;
                    } else {
                        i = R.color.__res_0x7f060187;
                    }
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mediaChooseActivity, i));
                    drawableMutate.setBounds(0, 0, UExKt.LIZIZ(20), UExKt.LIZIZ(20));
                    ((TextView) mediaChooseActivity._$_findCachedViewById(R.id._18d_res_0x7f0ab728)).setCompoundDrawables(drawableMutate, null, null, null);
                }
                TextView textView = (TextView) mediaChooseOptProxy.s._$_findCachedViewById(R.id._18d_res_0x7f0ab728);
                Resources resources = mediaChooseOptProxy.s.getResources();
                if (!z) {
                    i2 = R.color.__res_0x7f060187;
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
                ((MediaChooseActivity) aObjectS70S0200000_13.l0).Z3(true);
                ((TextView) ((MediaChooseActivity) aObjectS70S0200000_13.l0)._$_findCachedViewById(R.id.ce5)).setText(((MediaChooseActivity) aObjectS70S0200000_13.l0).getResources().getString(R.string.__res_0x7f113ba9, Integer.valueOf(value.size())));
                return;
            }
            ((MediaChooseActivity) aObjectS70S0200000_13.l0).Z3(false);
        }
    }

    public static final void onChanged$12(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) throws JSONException {
        boolean z;
        C1351240l9r c1351240l9r;
        C0LMC c0lmc;
        C554370Lhw c554370Lhw = (C554370Lhw) obj;
        Object obj2 = c554370Lhw.LIZJ.LIZIZ;
        C554280Lhn c554280Lhn = (C554280Lhn) aObjectS70S0200000_13.l0;
        InterfaceC2264641Ddj interfaceC2264641Ddj = (InterfaceC2264641Ddj) aObjectS70S0200000_13.l1;
        if (!c554280Lhn.f) {
            c554280Lhn.f = true;
            interfaceC2264641Ddj.onRefreshResult(c554370Lhw.LIZIZ, BaseDataFlowViewModel.this.q);
            FragmentActivity fragmentActivity = c554280Lhn.b;
            if (fragmentActivity != null) {
                C554890Lim.LIZ(fragmentActivity).a.setValue(Boolean.valueOf(BaseDataFlowViewModel.this.r));
                return;
            }
            return;
        }
        if (c554280Lhn.LIZ(c554370Lhw.LIZIZ)) {
            return;
        }
        if (!(obj2 instanceof C554410Li0) && !(obj2 instanceof C554420Li1)) {
            if (obj2 instanceof C554330Lhs) {
                Collection collection = ((C554330Lhs) obj2).LIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    String aid = ((Aweme) it.next()).getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    arrayList.add(aid);
                }
                interfaceC2264641Ddj.E71(new C0LO7(arrayList));
                return;
            }
            if (obj2 instanceof C554340Lht) {
                Fragment fragment = interfaceC2264641Ddj.getFragment();
                if (!(fragment instanceof C1351240l9r) || (c1351240l9r = (C1351240l9r) fragment) == null || (c0lmc = c1351240l9r.u) == null) {
                    return;
                }
                c0lmc.onItemDeleted(((C554340Lht) obj2).LIZ);
                return;
            }
            if (!(obj2 instanceof C554400Lhz)) {
                return;
            }
            if (((C554400Lhz) obj2).LIZJ) {
                Collection collection2 = c554370Lhw.LIZIZ;
                if (((Boolean) CommonDetailLoadLatestOptConfig.LIZ.getValue()).booleanValue()) {
                    z = BaseDataFlowViewModel.this.r;
                } else {
                    z = BaseDataFlowViewModel.this.q;
                }
                interfaceC2264641Ddj.onLoadLatestResult(collection2, z);
            } else {
                interfaceC2264641Ddj.onLoadMoreResult(c554370Lhw.LIZIZ, BaseDataFlowViewModel.this.q);
            }
            FragmentActivity fragmentActivity2 = c554280Lhn.b;
            if (fragmentActivity2 == null) {
                return;
            }
            C554890Lim.LIZ(fragmentActivity2).a.setValue(Boolean.valueOf(BaseDataFlowViewModel.this.r));
            return;
        }
        interfaceC2264641Ddj.onRefreshResult(c554370Lhw.LIZIZ, BaseDataFlowViewModel.this.q);
        FragmentActivity fragmentActivity3 = c554280Lhn.b;
        if (fragmentActivity3 == null) {
            return;
        }
        C554890Lim.LIZ(fragmentActivity3).a.setValue(Boolean.valueOf(BaseDataFlowViewModel.this.r));
    }

    public static final void onChanged$8(AObjectS70S0200000_13 aObjectS70S0200000_13, Object obj) {
        ChatWallpaperHelper chatWallpaperHelper;
        SessionInfo sessionInfo;
        ChatWallpaperHelper chatWallpaperHelper2;
        SessionInfo sessionInfo2;
        int iLIZIZ;
        C558270LoE c558270LoE = (C558270LoE) obj;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finalSetLiveData is set ");
        sb.append(c558270LoE.LIZIZ);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c558270LoE.LIZLLL) {
            Function1 function1 = (Function1) aObjectS70S0200000_13.l0;
            Intrinsics.checkNotNull(c558270LoE);
            function1.invoke(c558270LoE);
            return;
        }
        if (!ImChatBgNotifyBugfixSetting.LIZ() && Intrinsics.areEqual(((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJ, Boolean.valueOf(c558270LoE.LIZIZ)) && c558270LoE.LIZJ == ((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJFF) {
            Function1 function12 = (Function1) aObjectS70S0200000_13.l0;
            Intrinsics.checkNotNull(c558270LoE);
            function12.invoke(c558270LoE);
            return;
        }
        if (!Intrinsics.areEqual(((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJ, Boolean.valueOf(c558270LoE.LIZIZ))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("observeSetChanged, finalSet = ");
            sb2.append(c558270LoE.LIZIZ);
            IMLog.LIZIZ("ChatWallpaperHelper", StringBuilderCache.release(sb2));
            ((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJ = Boolean.valueOf(c558270LoE.LIZIZ);
            if (!IMChatThemeEntranceSettings.LIZ()) {
                View view = ((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LIZJ;
                if (c558270LoE.LIZIZ) {
                    iLIZIZ = 0;
                } else {
                    iLIZIZ = C558280LoF.LIZIZ();
                }
                view.setBackgroundColor(iLIZIZ);
            }
            Function1 function13 = (Function1) aObjectS70S0200000_13.l0;
            Intrinsics.checkNotNull(c558270LoE);
            function13.invoke(c558270LoE);
            if (IMChatThemeEntranceSettings.LIZ() && (sessionInfo2 = (chatWallpaperHelper2 = (ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJIIIZ) != null) {
                sessionInfo2.setChatWallpaperSet(chatWallpaperHelper2.LIZLLL());
            }
            SessionInfo sessionInfo3 = ((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJIIIZ;
            if (sessionInfo3 != null && sessionInfo3.getFromHalfScreen()) {
                return;
            }
            C1722330uoO.LIZIZ = true;
            if (!IMChatThemeEntranceSettings.LIZ() && (sessionInfo = (chatWallpaperHelper = (ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJIIIZ) != null) {
                sessionInfo.setChatWallpaperSet(chatWallpaperHelper.LIZLLL());
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("send wallpaper change event, hasWallpaperSet = ");
            sb3.append(((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJ);
            sb3.append(", isDarkWallpaper = ");
            sb3.append(((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJFF);
            IMLog.i("ChatWallpaperHelper", StringBuilderCache.release(sb3));
            EventBusWrapper.post(c558270LoE);
            return;
        }
        if (!((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LIZLLL()) {
            return;
        }
        boolean z = c558270LoE.LIZJ;
        ChatWallpaperHelper chatWallpaperHelper3 = (ChatWallpaperHelper) aObjectS70S0200000_13.l1;
        if (z == chatWallpaperHelper3.LJFF) {
            return;
        }
        chatWallpaperHelper3.LJFF = z;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("send wallpaper bright change event, hasWallpaperSet = ");
        sb4.append(((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJ);
        sb4.append(", isDarkWallpaper = ");
        sb4.append(((ChatWallpaperHelper) aObjectS70S0200000_13.l1).LJFF);
        IMLog.i("ChatWallpaperHelper", StringBuilderCache.release(sb4));
        Function1 function14 = (Function1) aObjectS70S0200000_13.l0;
        Intrinsics.checkNotNull(c558270LoE);
        function14.invoke(c558270LoE);
        EventBusWrapper.post(c558270LoE);
    }

    public AObjectS70S0200000_13(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
