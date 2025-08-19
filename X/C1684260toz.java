package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.ThumbConfig;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.profile.videocover.presenter.EditVideoCoverOperationPresenter;
import com.ss.android.ugc.aweme.profile.videocover.presenter.OtherVideoCoverPreviewPresenter;
import com.ss.android.ugc.aweme.profile.videocover.presenter.ProfileCoverSeekbarPresenter;
import com.ss.android.ugc.aweme.profile.videocover.presenter.SelfVideoCoverPreviewPresenter;
import com.ss.android.ugc.aweme.profile.videocover.presenter.VideoCoverViewModule;
import com.ss.android.ugc.aweme.profile.videocover.presenter.VideoPlayButtonPresenter;
import com.ss.android.ugc.aweme.profile.videocover.presenter.VideoSwitchModePresenter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* renamed from: X.0toz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684260toz extends AmeBaseFragment implements InterfaceC1684310tp4 {
    public Aweme e;
    public String f;
    public int h;
    public boolean j;
    public InterfaceC1684300tp3 k;
    public C1355650lGy l;

    /* renamed from: m, reason: collision with root package name */
    public C1049310dIs f3641m;
    public boolean n;
    public ChangeCoverPresenter o;
    public final ISimPlayer q;
    public Map<Integer, View> c = new LinkedHashMap();
    public final QUIManager d = new QUIManager();
    public String g = "";
    public boolean p = true;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/videocover/VideoCoverFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoCoverFragmentV2";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        pauseVideo();
    }

    public final void mute() {
        C09DR player;
        this.n = true;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.d);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.mute();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.q.release();
        this.d.unbind(DVideoContainerModule.class);
        ((LinkedHashMap) this.c).clear();
    }

    public final void pauseVideo() {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.d);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.pause();
        }
    }

    public final void unMute() {
        C09DR player;
        this.n = false;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.d);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.unMute();
        }
    }

    public C1684260toz() {
        ISimPlayer iSimPlayer = C1690690tzM.LIZ(true, true).LIZ;
        Intrinsics.checkNotNullExpressionValue(iSimPlayer, "getSimPlayer(...)");
        this.q = iSimPlayer;
    }

    public final void uV() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.iv_close);
        int iLJIILIIL = C14HE.LJIILIIL(view_$_findCachedViewById.getContext());
        if (iLJIILIIL > 0) {
            ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iLJIILIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, marginLayoutParams);
        }
    }

    public final void vV() {
        InterfaceC1684300tp3 interfaceC1684300tp3;
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF;
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF2;
        if (Intrinsics.areEqual(this.f, "BRAND_VIDEO_COVER")) {
            InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.d);
            if (interfaceC1684230towLIZIZ != null && (interfaceC1684290tp2LJFF = interfaceC1684230towLIZIZ.LJFF()) != null && interfaceC1684290tp2LJFF.isFullScreen()) {
                InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.d);
                if (interfaceC1684230towLIZIZ2 != null && (interfaceC1684290tp2LJFF2 = interfaceC1684230towLIZIZ2.LJFF()) != null) {
                    interfaceC1684290tp2LJFF2.exitFullScreen();
                    return;
                }
                return;
            }
            InterfaceC1684300tp3 interfaceC1684300tp32 = this.k;
            if (interfaceC1684300tp32 == null) {
                return;
            }
            interfaceC1684300tp32.onBackPressed();
            return;
        }
        if (!Intrinsics.areEqual(this.f, "COMMON_VIDEO_COVER") || (interfaceC1684300tp3 = this.k) == null) {
            return;
        }
        interfaceC1684300tp3.onBackPressed();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.iv_close));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close)) != null) {
                this.c.put(Integer.valueOf(R.id.iv_close), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.08ru] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        int i;
        boolean z;
        SeekbarConfig defaultSeekbarStyle;
        ThumbConfig thumbConfig;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("fragment_type", "")) == null) {
            string = "";
        }
        this.f = string;
        Bundle arguments2 = getArguments();
        int i2 = 0;
        if (arguments2 != null) {
            i = arguments2.getInt("preview_mode", 0);
        } else {
            i = 0;
        }
        this.h = i;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string2 = arguments3.getString("extra_event_type", "")) != null) {
            str = string2;
        }
        this.g = str;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            z = arguments4.getBoolean("open_action_sheet");
        } else {
            z = false;
        }
        this.j = z;
        C1683830toI c1683830toI = new C1683830toI(DPlayerScene.PROFILE_VIDEO_COVER);
        c1683830toI.LJII(this.q);
        C1683940toT c1683940toT = c1683830toI.LIZ.LJIILL;
        c1683940toT.LIZIZ = R.id.smr;
        c1683940toT.LIZ = false;
        ?? r0 = new Object() { // from class: X.08ru
            {
                int i3 = C2292808rr.LIZIZ;
                new ViewGroup.LayoutParams(i3, i3);
            }
        };
        DClientConfig dClientConfig = c1683830toI.LIZ;
        dClientConfig.LJIIL = r0;
        dClientConfig.LJI = Integer.valueOf(R.layout.__res_0x7f0d2acf);
        c1683830toI.LIZLLL(new OBasePlayerPresenter() { // from class: X.0to6
            @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C1683700to5 c1683700to5;
                Aweme aweme;
                C1355650lGy c1355650lGy;
                InterfaceC1684230tow interfaceC1684230tow;
                C09DR player;
                super.onBind(qModel);
                if ((qModel instanceof C1683700to5) && (c1683700to5 = (C1683700to5) qModel) != null && (aweme = c1683700to5.a) != null && (c1355650lGy = c1683700to5.b.LJ) != null && (interfaceC1684230tow = this.a) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                    player.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS506S0200000_33(c1355650lGy, c1683700to5, 88)));
                }
            }
        });
        c1683830toI.LIZLLL(new VideoPlayButtonPresenter());
        if (Intrinsics.areEqual(this.f, "BRAND_VIDEO_COVER")) {
            c1683830toI.LIZLLL(new VideoSwitchModePresenter());
        }
        c1683830toI.LIZLLL(new SelfVideoCoverPreviewPresenter(this.o));
        c1683830toI.LIZLLL(new OtherVideoCoverPreviewPresenter());
        c1683830toI.LIZLLL(new EditVideoCoverOperationPresenter());
        c1683830toI.LIZ(new VideoCoverViewModule());
        C1682540tmD c1682540tmD = new C1682540tmD(i2);
        OSeekbarConfig oSeekbarConfig = c1682540tmD.LIZIZ;
        if (oSeekbarConfig != null) {
            oSeekbarConfig.setUseTimeDesc(false);
        }
        c1682540tmD.LIZIZ.getSeekbarConfig().LIZLLL = false;
        c1682540tmD.LIZJ = R.id._4i8_res_0x7f0ac61b;
        c1682540tmD.LIZIZ.getSeekbarConfig().LIZIZ = Integer.valueOf(R.layout.__res_0x7f0d2a4b);
        ((ArrayList) c1682540tmD.LIZIZ.c).add(new ProfileCoverSeekbarPresenter());
        c1682540tmD.LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.ConstTextInverse));
        c1682540tmD.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f06009d));
        c1682540tmD.LJJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f06008e));
        float f = 12;
        c1682540tmD.LJJIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        Drawable drawable = ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f084276);
        if (drawable != null && (defaultSeekbarStyle = c1682540tmD.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle()) != null && (thumbConfig = defaultSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.LJFF = drawable;
        }
        c1683830toI.LIZ(c1682540tmD.LJIILIIL());
        DClientConfig dClientConfig2 = c1683830toI.LIZ;
        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfig2, dClientConfig2.LJ, dClientConfig2.LJFF);
        QUIManager qUIManager = this.d;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(dVideoContainerModule, contextRequireContext, this);
        this.f3641m = (C1049310dIs) C09CR.LIZ(this.d, C1049310dIs.class);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF;
        NextLiveData<Boolean> nextLiveData;
        C1354560lFD c1354560lFDLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        C09DR player;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final Aweme aweme = this.e;
        if (aweme != null) {
            if (C1683800toF.LIZ(aweme)) {
                this.n = true;
            }
            this.d.bind(DVideoContainerModule.class, new C1683700to5(aweme, new C1355440lGd(this.f, this.h, this.g, this.p, this.l, this.n, this.j)));
            InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.d);
            if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                final String str = this.g;
                player.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI(aweme, str, str) { // from class: X.07iE
                    public final Aweme LIZ;
                    public final String LIZIZ;
                    public final int LIZJ;
                    public final String LIZLLL;
                    public final String LJ;
                    public final String LJFF;

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LJ() {
                        return false;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> onReportVideoPlayEvent() {
                        return null;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> onReportVideoPlayFinishEvent() {
                        return null;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> onReportVideoPlayTimeEvent() {
                        return null;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> commonParams() {
                        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", this.LIZ.getAid()), TuplesKt.to("author_id", this.LIZ.getAuthorUid()), TuplesKt.to("aweme_type", Integer.valueOf(this.LIZ.getAwemeType())), TuplesKt.to("play_mode", this.LIZIZ), TuplesKt.to("is_landscape_status", Integer.valueOf(this.LIZJ)), TuplesKt.to("enter_from", this.LIZLLL), TuplesKt.to("enter_method", this.LJ), TuplesKt.to("previous_page", this.LJFF));
                        mapMutableMapOf.putAll(MapsKt__MapsKt.emptyMap());
                        return mapMutableMapOf;
                    }

                    {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(str, "enterFrom");
                        Intrinsics.checkNotNullParameter(str, "previousPage");
                        this.LIZ = aweme;
                        this.LIZIZ = LiveAudienceAvatarConfig.DEFAULT;
                        this.LIZJ = 0;
                        this.LIZLLL = str;
                        this.LJ = "";
                        this.LJFF = str;
                    }
                });
            }
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (c1354560lFDLIZ = C1352600lC3.LIZ(parentFragment)) != null && (mutableLiveData = c1354560lFDLIZ.e) != null) {
                mutableLiveData.observe(getViewLifecycleOwner(), new C1314604yT(new ALambdaS917S0100000_33(this, 601)));
            }
            if (getActivity() != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                C1352600lC3.LIZIZ(fragmentActivityRequireActivity).e.observe(getViewLifecycleOwner(), new C1314604yT(new ALambdaS917S0100000_33(this, 602)));
            }
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_close);
        uV();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3599));
        C1049310dIs c1049310dIs = this.f3641m;
        if (c1049310dIs != null && (nextLiveData = c1049310dIs.d) != null) {
            nextLiveData.observe(getViewLifecycleOwner(), new C1314604yT(new ALambdaS888S0100000_4(imageView, 656)));
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.d);
        if (interfaceC1684230towLIZIZ2 != null && (interfaceC1684290tp2LJFF = interfaceC1684230towLIZIZ2.LJFF()) != null) {
            interfaceC1684290tp2LJFF.LJJZZIII(new InterfaceC1685910tre() { // from class: X.0tp0
                @Override // X.InterfaceC1685910tre
                public final void LJJJJLI() {
                }

                @Override // X.InterfaceC1685910tre
                public final void LLJILLL() {
                }

                @Override // X.InterfaceC1685910tre
                public final void LLJJIJIL() {
                    Boolean boolValueOf;
                    InterfaceC1684290tp2 interfaceC1684290tp2LJFF2;
                    C1684260toz c1684260toz = this.a;
                    InterfaceC1684300tp3 interfaceC1684300tp3 = c1684260toz.k;
                    if (interfaceC1684300tp3 != null) {
                        InterfaceC1684230tow interfaceC1684230towLIZIZ3 = C872460Y4j.LIZIZ(c1684260toz.d);
                        if (interfaceC1684230towLIZIZ3 != null && (interfaceC1684290tp2LJFF2 = interfaceC1684230towLIZIZ3.LJFF()) != null) {
                            boolValueOf = Boolean.valueOf(interfaceC1684290tp2LJFF2.isFullScreen());
                        } else {
                            boolValueOf = null;
                        }
                        interfaceC1684300tp3.LIZ(C098S.LIZIZ(boolValueOf));
                    }
                    this.a.uV();
                }

                @Override // X.InterfaceC1685910tre
                public final void LJJLIL(C1683440tnf screenSize) {
                    Intrinsics.checkNotNullParameter(screenSize, "screenSize");
                }

                @Override // X.InterfaceC1685910tre
                public final void LJL(C1683440tnf screenSize) {
                    Intrinsics.checkNotNullParameter(screenSize, "screenSize");
                }

                @Override // X.InterfaceC1685910tre
                public final void LJJZ(C1683440tnf screenSize) {
                    Boolean boolValueOf;
                    InterfaceC1684290tp2 interfaceC1684290tp2LJFF2;
                    Intrinsics.checkNotNullParameter(screenSize, "screenSize");
                    C1684260toz c1684260toz = this.a;
                    InterfaceC1684300tp3 interfaceC1684300tp3 = c1684260toz.k;
                    if (interfaceC1684300tp3 != null) {
                        InterfaceC1684230tow interfaceC1684230towLIZIZ3 = C872460Y4j.LIZIZ(c1684260toz.d);
                        if (interfaceC1684230towLIZIZ3 != null && (interfaceC1684290tp2LJFF2 = interfaceC1684230towLIZIZ3.LJFF()) != null) {
                            boolValueOf = Boolean.valueOf(interfaceC1684290tp2LJFF2.isFullScreen());
                        } else {
                            boolValueOf = null;
                        }
                        interfaceC1684300tp3.LIZ(C098S.LIZIZ(boolValueOf));
                    }
                    this.a.uV();
                }
            });
        }
        InterfaceC1684300tp3 interfaceC1684300tp3 = this.k;
        if (interfaceC1684300tp3 != null) {
            interfaceC1684300tp3.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.d.rootView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        NextLiveData<C1345650l0q> nextLiveData;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C1049310dIs c1049310dIs = this.f3641m;
        if (c1049310dIs != null && (nextLiveData = c1049310dIs.e) != null) {
            nextLiveData.setValue(new C1345650l0q(i, i2, intent));
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC1684310tp4
    public final void wB(long j, long j2, boolean z) {
        C09DR player;
        this.l = new C1355650lGy(z, j, j2);
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.d);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.LJJLIL(z, TuplesKt.to(Long.valueOf(j), Long.valueOf(j2)));
            player.resume();
            if (this.n) {
                player.mute();
            } else {
                player.unMute();
            }
        }
    }
}
