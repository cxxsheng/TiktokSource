package X;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DefaultFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1;
import com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.im.abtest.ABAwemeRecEmojiCheckFilterSetting;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveFetchHeartbeatChannel;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleBtnFlashSetting;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0v4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732220v4L extends IMCommonDetailBottomView implements InterfaceC1732010v40, InterfaceC1732400v4d {
    public static final /* synthetic */ int F = 0;
    public String A;
    public ReplyEditManager B;
    public Message C;
    public final QUIManager D;
    public final Lazy E;
    public InterfaceC559370Lq0 s;

    /* renamed from: t, reason: collision with root package name */
    public SearchableEditText f3708t;
    public View u;
    public ViewGroup v;
    public View w;
    public View x;
    public View y;
    public ReplyInputManager z;

    @Override // X.InterfaceC1732010v40
    public final void LIZLLL() {
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1732010v40
    public final Aweme LJ() {
        return LJJIIJ();
    }

    @Override // X.InterfaceC1732010v40
    public final Fragment LIZ() {
        AbstractC1970207gv abstractC1970207gv;
        Object obj = this.s;
        if (!(obj instanceof C0LMC) || (abstractC1970207gv = (AbstractC1970207gv) obj) == null) {
            return null;
        }
        return abstractC1970207gv.getFragment();
    }

    @Override // X.InterfaceC1732010v40
    public final FeedParam LIZIZ() {
        InterfaceC559370Lq0 interfaceC559370Lq0 = this.s;
        if (interfaceC559370Lq0 != null) {
            return interfaceC559370Lq0.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1732010v40
    public final Aweme LIZJ() {
        InterfaceC559370Lq0 interfaceC559370Lq0 = this.s;
        if (interfaceC559370Lq0 == null) {
            return null;
        }
        return interfaceC559370Lq0.LLILIL();
    }

    public final Aweme LJJIIJ() {
        Aweme awemeB2;
        InterfaceC559370Lq0 interfaceC559370Lq0 = this.s;
        if (interfaceC559370Lq0 == null || (awemeB2 = interfaceC559370Lq0.b2()) == null) {
            return new Aweme();
        }
        return awemeB2;
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() throws JSONException {
        ShowImCameraAnimHelper showImCameraAnimHelperLIZLLL;
        this.s = null;
        EventBusWrapper.unregister(this);
        ReplyInputManager replyInputManager = this.z;
        if (replyInputManager != null) {
            C1056660dUj.LIZJ(BusinessType.FEED_VIDEO, replyInputManager);
        }
        ReplyEditManager replyEditManager = this.B;
        if (replyEditManager != null) {
            ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = replyEditManager.g;
            if (activeFetchHeartbeatChannel != null) {
                activeFetchHeartbeatChannel.LJI(true);
            }
            if (replyEditManager.a.LJFF() && (showImCameraAnimHelperLIZLLL = replyEditManager.LIZLLL()) != null) {
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                C530160Kjz observer = (C530160Kjz) showImCameraAnimHelperLIZLLL.LJJIII.getValue();
                messageOperatorImplLIZ.getClass();
                Intrinsics.checkNotNullParameter(observer, "observer");
                GlobalMsgObserver.a.removeObserver(observer);
            }
        }
        if (((Boolean) this.E.getValue()).booleanValue()) {
            QUIManager qUIManager = this.D;
            DefaultFeedBottomModuleWrapper.LJIIIIZZ().LIZJ();
            Intrinsics.checkNotNull(null);
            qUIManager.unbind(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView
    public final void LJJIII() {
        InterfaceC1732010v40 interfaceC1732010v40;
        FeedParam feedParamLIZIZ;
        Message messageLJIIL;
        Message messageLJIIL2;
        DmtEditText dmtEditText;
        ReplyInputManager replyInputManager = this.z;
        if (replyInputManager != null) {
            replyInputManager.LJJIIJ();
            ReplyInputManager replyInputManager2 = this.z;
            if (replyInputManager2 != null && (dmtEditText = replyInputManager2.b) != null) {
                dmtEditText.setText("");
            }
            Message message = this.C;
            ReplyInputManager replyInputManager3 = this.z;
            if (replyInputManager3 != null) {
                messageLJIIL = replyInputManager3.LJIIL();
            } else {
                messageLJIIL = null;
            }
            if (!Intrinsics.areEqual(message, messageLJIIL)) {
                ReplyEditManager replyEditManager = this.B;
                if (replyEditManager != null) {
                    if (replyEditManager.a.LJFF()) {
                        replyEditManager.a.LJIIZILJ("show", null);
                    }
                    if ((((Number) ABAwemeRecEmojiCheckFilterSetting.LIZ.getValue()).intValue() & 2) == 2) {
                        replyEditManager.LJI(replyEditManager.l);
                    }
                }
                ReplyInputManager replyInputManager4 = this.z;
                if (replyInputManager4 != null) {
                    messageLJIIL2 = replyInputManager4.LJIIL();
                } else {
                    messageLJIIL2 = null;
                }
                this.C = messageLJIIL2;
            }
            LJJIIJZLJL(false);
        }
        if (((Boolean) this.E.getValue()).booleanValue()) {
            QUIManager qUIManager = this.D;
            DefaultFeedBottomModuleWrapper.LJIIIIZZ().LIZJ();
            Intrinsics.checkNotNull(null);
            IFeedBottomModuleWrapper iFeedBottomModuleWrapperLJIIIIZZ = DefaultFeedBottomModuleWrapper.LJIIIIZZ();
            boolean z = this.s instanceof C0LMC;
            ReplyInputManager replyInputManager5 = this.z;
            if (replyInputManager5 != null && (interfaceC1732010v40 = replyInputManager5.e) != null && (feedParamLIZIZ = interfaceC1732010v40.LIZIZ()) != null) {
                feedParamLIZIZ.getEventType();
            }
            iFeedBottomModuleWrapperLJIIIIZZ.LIZ();
            qUIManager.bind(null, null);
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJLI(int i) {
        this.n = i;
        LJJIII();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0v4M] */
    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Object tag;
        FeedParam feedParam;
        ViewGroup viewGroupLJFF;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SearchableEditText searchableEditText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Context mContext = this.d;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        this.z = new ReplyInputManager(mContext, this);
        ?? r2 = new InterfaceC1732190v4I() { // from class: X.0v4M
            @Override // X.InterfaceC1732190v4I
            public final void LIZ() {
            }

            @Override // X.InterfaceC1732190v4I
            public final Aweme getAweme() {
                return this.LIZ.LJJIIJ();
            }

            @Override // X.InterfaceC1732190v4I
            public final String getEnterFrom() {
                String str = this.LIZ.A;
                if (str == null) {
                    return "";
                }
                return str;
            }

            @Override // X.InterfaceC1732190v4I
            public final String getPreviousPage() {
                String previousPage;
                FeedParam feedParam2 = this.LIZ.o;
                if (feedParam2 == null || (previousPage = feedParam2.getPreviousPage()) == null) {
                    return "";
                }
                return previousPage;
            }
        };
        ReplyInputManager replyInputManager = this.z;
        Intrinsics.checkNotNull(replyInputManager);
        this.B = new ReplyEditManager(replyInputManager, r2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof FeedParam) {
            feedParam = (FeedParam) tag;
        } else {
            feedParam = null;
        }
        this.o = feedParam;
        if (feedParam != null) {
            this.A = feedParam.getEventType();
        }
        ReplyEditManager replyEditManager = this.B;
        if (replyEditManager != null) {
            viewGroupLJFF = replyEditManager.LJFF(view);
        } else {
            viewGroupLJFF = null;
        }
        this.v = viewGroupLJFF;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0b_res_0x7f0a0472);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssn);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            searchableEditText = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.msg_et);
        } else {
            searchableEditText = null;
        }
        this.f3708t = searchableEditText;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._03f_res_0x7f0ab01b);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ztx);
        }
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        EventBusWrapper.register(this);
        this.x = view;
    }

    public final void LJJIIJZLJL(boolean z) {
        View view;
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannelLJIILJJIL;
        View view2;
        ShowImCameraAnimHelper showImCameraAnimHelperLIZLLL;
        SimpleDraweeView simpleDraweeView;
        ImageView imageView;
        ImageView imageView2;
        SessionInfo sessionInfo;
        View view3;
        final AvatarImageView avatarImageView;
        Message message;
        int i;
        Aweme awemeLJIIIIZZ;
        Message messageLJIIL;
        StoryVideoContent storyVideoContent;
        SessionInfo sessionInfo2;
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            ReplyInputManager replyInputManager = this.z;
            if ((replyInputManager != null && (sessionInfo2 = replyInputManager.f10442m) != null && (5 == sessionInfo2.getChatType() || 7 == sessionInfo2.getChatType())) || ((message = this.C) != null && message.getMsgType() == 155)) {
                i = 8;
                viewGroup.setVisibility(i);
            } else {
                ReplyInputManager replyInputManager2 = this.z;
                if (replyInputManager2 != null && (awemeLJIIIIZZ = replyInputManager2.LJIIIIZZ()) != null && awemeLJIIIIZZ.getAwemeType() == 6000) {
                    if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 53, 509}).contains(Integer.valueOf(C21629519e6.LJIIIIZZ(LJJIIJ())))) {
                        if (C21629519e6.LJIIIIZZ(LJJIIJ()) == 30) {
                            ReplyInputManager replyInputManager3 = this.z;
                            if (replyInputManager3 != null) {
                                messageLJIIL = replyInputManager3.LJIIL();
                            } else {
                                messageLJIIL = null;
                            }
                            BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLJIIL);
                            if (!(baseContentLIZ instanceof StoryVideoContent) || (storyVideoContent = (StoryVideoContent) baseContentLIZ) == null || (!storyVideoContent.isXAppMsgVideo())) {
                            }
                            viewGroup.setVisibility(i);
                        }
                    }
                    i = 8;
                    viewGroup.setVisibility(i);
                }
                i = 0;
                viewGroup.setVisibility(i);
            }
        }
        final ReplyEditManager replyEditManager = this.B;
        if (replyEditManager != null) {
            if (z && (view3 = replyEditManager.l) != null && (avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.c00)) != null && replyEditManager.a.LJIILIIL().LIZIZ()) {
                TimonTransmit.android_view_View_post(avatarImageView, new Runnable() { // from class: X.0uN2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1707880uR5.LIZLLL(avatarImageView);
                    }
                });
            }
            ReplyInputManager replyInputManager4 = replyEditManager.a;
            if ((replyInputManager4 == null || (sessionInfo = replyInputManager4.f10442m) == null || !sessionInfo.isGroupChat() || sessionInfo.groupDisableVoipEntranceReason() == NoEntranceReason.ENABLE) && PlatformAbility.LIZIZ.getFeedLiveShare().canCreateFlsRoom()) {
                Aweme awemeLIZ = C559510LqE.LIZ(replyEditManager.a.LJIIIIZZ());
                if ((awemeLIZ instanceof Aweme) && awemeLIZ != null && awemeLIZ.getAid() != null) {
                    InterfaceC1732240v4N interfaceC1732240v4N = (InterfaceC1732240v4N) replyEditManager.j.getValue();
                    if (interfaceC1732240v4N != null) {
                        interfaceC1732240v4N.LJIJJ();
                    }
                } else if (S4() == null && (view = replyEditManager.f) != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0v4b
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PagerAdapter pagerAdapterS4 = this.S4();
                            if (pagerAdapterS4 != null) {
                                final ReplyEditManager replyEditManager2 = replyEditManager;
                                final InterfaceC1732400v4d interfaceC1732400v4d = this;
                                pagerAdapterS4.registerDataSetObserver(new DataSetObserver() { // from class: X.0v4a
                                    @Override // android.database.DataSetObserver
                                    public final void onChanged() {
                                        InterfaceC1732240v4N interfaceC1732240v4N2 = (InterfaceC1732240v4N) replyEditManager2.j.getValue();
                                        if (interfaceC1732240v4N2 != null) {
                                            replyEditManager2.getClass();
                                            interfaceC1732240v4N2.LJIJJ();
                                        }
                                        PagerAdapter pagerAdapterS42 = interfaceC1732400v4d.S4();
                                        if (pagerAdapterS42 != null) {
                                            pagerAdapterS42.unregisterDataSetObserver(this);
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
                if (!C575930Mbc.LIZLLL(replyEditManager.a.LJIIL())) {
                    ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = replyEditManager.g;
                    if (activeFetchHeartbeatChannel != null) {
                        activeFetchHeartbeatChannel.LJI(true);
                    }
                    replyEditManager.g = null;
                    InterfaceC1732240v4N interfaceC1732240v4N2 = (InterfaceC1732240v4N) replyEditManager.j.getValue();
                    if (interfaceC1732240v4N2 != null) {
                        activeFetchHeartbeatChannelLJIILJJIL = interfaceC1732240v4N2.LJIILJJIL(replyEditManager.a.f10442m);
                    } else {
                        activeFetchHeartbeatChannelLJIILJJIL = null;
                    }
                    replyEditManager.g = activeFetchHeartbeatChannelLJIILJJIL;
                    if (activeFetchHeartbeatChannelLJIILJJIL != null) {
                        activeFetchHeartbeatChannelLJIILJJIL.LIZLLL();
                    }
                }
            }
            View view4 = replyEditManager.l;
            if (view4 != null && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.c00)) != null) {
                String strLJ = replyEditManager.LJ();
                if (ImStoryChangeForCameraIconExperiment.LIZ(strLJ) && C1748690vUu.LIZ(strLJ) && replyEditManager.a.LJ()) {
                    simpleDraweeView.setImageResource(R.drawable.im_ic_change_picture_detail_bottom);
                    View rootView = simpleDraweeView.getRootView();
                    if (rootView != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.c04)) != null) {
                        imageView2.setImageResource(R.drawable.im_ic_change_picture_detail_bottom);
                    }
                } else {
                    simpleDraweeView.setImageResource(R.drawable.im_ic_im_camera_black_night);
                    View rootView2 = simpleDraweeView.getRootView();
                    if (rootView2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.c04)) != null) {
                        imageView.setImageResource(R.drawable.im_ic_im_camera_black_night);
                    }
                }
            }
            if (!((Boolean) ImTakeSameStyleBtnFlashSetting.LIZ.getValue()).booleanValue() || !PlatformAbility.LIZIZ.getVideoPublish().LIZIZ(C559510LqE.LIZ(replyEditManager.a.LJIIIIZZ()))) {
                Aweme awemeLIZ2 = C559510LqE.LIZ(replyEditManager.a.LJIIIIZZ());
                if ((awemeLIZ2 instanceof Aweme) && awemeLIZ2 != null && awemeLIZ2.getAid() != null) {
                    ShowImCameraAnimHelper showImCameraAnimHelperLIZLLL2 = replyEditManager.LIZLLL();
                    if (showImCameraAnimHelperLIZLLL2 != null) {
                        Set<Integer> set = ShowImCameraAnimHelper.LJJIIZI;
                        showImCameraAnimHelperLIZLLL2.LJIIJ(false);
                    }
                } else if (S4() == null && (view2 = replyEditManager.f) != null) {
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0v4c
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PagerAdapter pagerAdapterS4 = this.S4();
                            if (pagerAdapterS4 != null) {
                                final ReplyEditManager replyEditManager2 = replyEditManager;
                                final InterfaceC1732400v4d interfaceC1732400v4d = this;
                                pagerAdapterS4.registerDataSetObserver(new DataSetObserver() { // from class: X.0v4Z
                                    @Override // android.database.DataSetObserver
                                    public final void onChanged() {
                                        ShowImCameraAnimHelper showImCameraAnimHelperLIZLLL3 = replyEditManager2.LIZLLL();
                                        if (showImCameraAnimHelperLIZLLL3 != null) {
                                            replyEditManager2.getClass();
                                            Set<Integer> set2 = ShowImCameraAnimHelper.LJJIIZI;
                                            showImCameraAnimHelperLIZLLL3.LJIIJ(false);
                                        }
                                        PagerAdapter pagerAdapterS42 = interfaceC1732400v4d.S4();
                                        if (pagerAdapterS42 != null) {
                                            pagerAdapterS42.unregisterDataSetObserver(this);
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            }
            if (!replyEditManager.h || ((showImCameraAnimHelperLIZLLL = replyEditManager.LIZLLL()) != null && showImCameraAnimHelperLIZLLL.LJ())) {
                LinearLayout linearLayout = replyEditManager.d;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            } else {
                LinearLayout linearLayout2 = replyEditManager.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
            }
            replyEditManager.LJII();
            if (replyEditManager.a.LJFF() && z) {
                replyEditManager.a.LJIIZILJ("show", null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1732220v4L(View mView, C0LMC c0lmc) {
        ViewGroup.LayoutParams layoutParams;
        int paddingBottom;
        ReplyEditManager replyEditManager;
        ViewGroup viewGroup;
        InterfaceC1732010v40 interfaceC1732010v40;
        FeedParam feedParamLIZIZ;
        super(mView);
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.s = c0lmc;
        QUIManager qUIManager = new QUIManager();
        this.D = qUIManager;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 334));
        this.E = lazy;
        View view = this.e;
        if (((Boolean) lazy.getValue()).booleanValue() && (viewGroup = this.v) != null) {
            DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1 defaultFeedBottomModuleWrapper$getEmptyQUIModule$1LIZLLL = DefaultFeedBottomModuleWrapper.LJIIIIZZ().LIZLLL(viewGroup);
            Context mContext = this.d;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(defaultFeedBottomModuleWrapper$getEmptyQUIModule$1LIZLLL, mContext);
            DefaultFeedBottomModuleWrapper.LJIIIIZZ().LIZJ();
            Intrinsics.checkNotNull(null);
            IFeedBottomModuleWrapper iFeedBottomModuleWrapperLJIIIIZZ = DefaultFeedBottomModuleWrapper.LJIIIIZZ();
            boolean z = this.s instanceof C0LMC;
            ReplyInputManager replyInputManager = this.z;
            if (replyInputManager != null && (interfaceC1732010v40 = replyInputManager.e) != null && (feedParamLIZIZ = interfaceC1732010v40.LIZIZ()) != null) {
                feedParamLIZIZ.getEventType();
            }
            iFeedBottomModuleWrapperLJIIIIZZ.LIZ();
            qUIManager.bind(null, null);
        }
        ReplyInputManager replyInputManager2 = this.z;
        if (replyInputManager2 != null && this.d != null && (replyEditManager = this.B) != null) {
            Intrinsics.checkNotNull(replyInputManager2);
            replyEditManager.LIZ(replyInputManager2, this.f3708t, this.A);
        }
        SearchableEditText searchableEditText = this.f3708t;
        if (searchableEditText != null) {
            layoutParams = searchableEditText.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = UnitUtils.dp2px(10.0d);
        marginLayoutParams.setMarginStart(UnitUtils.dp2px(10.0d));
        SearchableEditText searchableEditText2 = this.f3708t;
        if (searchableEditText2 != null) {
            searchableEditText2.setTextDirection(3);
        }
        SearchableEditText searchableEditText3 = this.f3708t;
        if (searchableEditText3 != null) {
            searchableEditText3.setTextAlignment(5);
        }
        ReplyEditManager replyEditManager2 = this.B;
        if (replyEditManager2 != null) {
            replyEditManager2.l = view;
            replyEditManager2.LJI(view);
        }
        ViewGroup viewGroup2 = this.v;
        if (viewGroup2 != null) {
            int paddingTop = viewGroup2.getPaddingTop();
            ViewGroup viewGroup3 = this.v;
            if (viewGroup3 != null) {
                paddingBottom = viewGroup3.getPaddingBottom();
            } else {
                paddingBottom = 0;
            }
            viewGroup2.setPadding(0, paddingTop, 0, paddingBottom);
        }
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        ViewGroup viewGroup4 = this.v;
        View view2 = this.w;
        View view3 = this.y;
        c14he.getClass();
        C14HE.LIZIZ(viewGroup4, view2, view3);
        ReplyInputManager replyInputManager3 = this.z;
        this.C = replyInputManager3 != null ? replyInputManager3.LJIIL() : null;
        LJJIIJZLJL(true);
    }
}
