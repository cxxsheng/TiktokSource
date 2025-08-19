package X;

import Y.AObjectS308S0100000_17;
import Y.ARunnableS154S0200000_17;
import Y.ATListenerS251S0000000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.adapter.VideoCoverAdapter;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.shortvideo.widget.ChooseVideoCoverView;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VESize;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SBJ, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0SBJ extends Fragment implements C0SBM, SceneInterface {
    public static final /* synthetic */ int A = 0;
    public ChooseVideoCoverView c;
    public View d;
    public DmtTextView e;
    public View f;
    public ViewGroup g;
    public FrameLayout h;
    public FrameLayout j;
    public ViewGroup k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f2151m;
    public RoundedCornerMaskView n;
    public C02XT o;
    public HandlerC285110Azi p;
    public C0SBH q;
    public float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC679930Qey f2152t;
    public volatile boolean u;
    public float v;
    public boolean w;
    public int y;
    public String x = "";
    public final C0SBK z = new VECommonCallback() { // from class: X.0SBK
        @Override // com.ss.android.vesdk.VECommonCallback
        public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
            VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
        }

        @Override // com.ss.android.vesdk.VECommonCallback
        public final void onCallback(int i, int i2, float f, String str) {
            C0SBH c0sbh;
            C0S1H editor;
            int i3;
            C0SBJ c0sbj = this.LIZ;
            if (i != 4101) {
                c0sbj.getClass();
                return;
            }
            if (!c0sbj.s || (c0sbh = c0sbj.q) == null || (editor = c0sbh.getEditor()) == null) {
                return;
            }
            VESize vESizeLJII = editor.LJII();
            int i4 = vESizeLJII.width;
            if (i4 != 0 && (i3 = vESizeLJII.height) != 0) {
                Bitmap bitmapLJJIFFI = editor.LJJIFFI(c0sbj.c.LIZIZ(i4, i3).width());
                if (bitmapLJJIFFI == null) {
                    return;
                }
                ThreadUtils.LIZIZ(new ARunnableS154S0200000_17(c0sbj, bitmapLJJIFFI, 3));
                return;
            }
            C1145460fnx c1145460fnx = C1145460fnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shit happens, video resolution is ");
            sb.append(vESizeLJII.width);
            sb.append("x");
            sb.append(vESizeLJII.height);
            C1G59.LIZJ(c1145460fnx, StringBuilderCache.release(sb));
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/vechoosecover/VEChooseVideoCoverFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VEChooseVideoCoverFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.u = false;
        wV(this.v);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        AbstractC721320SBb abstractC721320SBb;
        if ((this.c.getAdapter() instanceof VideoCoverAdapter) && (abstractC721320SBb = (AbstractC721320SBb) this.c.getAdapter()) != null) {
            abstractC721320SBb.release();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.u = true;
        QmiHandler.removeCallbacksAndMessages2(this.p, null);
        this.q.LLJLIL().LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof C0SBH) {
            this.q = (C0SBH) context;
            return;
        }
        throw new IllegalStateException("context must implement ArgumentsDependency");
    }

    public final void uV(float f) {
        vV(f);
        this.c.setVideoCoverXWithPercent(f);
        this.d.setX(this.c.getVideoCoverViewCenterX());
        VideoPublishEditModel model = this.q.getModel();
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getCoverPublishModel().getAiCoverStartTime() != 0.0f && model.getCoverPublishModel().isAiRecommendCover()) {
            PublishMobHelper.LIZIZ(this.q.getModel());
        }
    }

    public final void wV(final float f) {
        this.v = f;
        ChooseCoverVideoPlayerController chooseCoverVideoPlayerControllerLLJLIL = this.q.LLJLIL();
        chooseCoverVideoPlayerControllerLLJLIL.getClass();
        chooseCoverVideoPlayerControllerLLJLIL.LJFF.setValue(C715290Ruu.LIZJ());
        chooseCoverVideoPlayerControllerLLJLIL.LJFF.setValue(C715290Ruu.LIZ());
        this.p.postDelayed(new Runnable() { // from class: X.0SBL
            @Override // java.lang.Runnable
            public final void run() {
                C0SBJ c0sbj = this.a;
                float f2 = f;
                if (!c0sbj.u) {
                    c0sbj.s = false;
                    c0sbj.q.LLJLIL().LIZLLL(f2);
                    c0sbj.wV(f2);
                }
            }
        }, 1000L);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "VEChooseVideoCoverFragment_onActivityCreated_mSafeHandler");
        this.p = handlerC285110Azi;
        this.c.setOnScrollListener(this);
        VideoPublishEditModel model = this.q.getModel();
        final ChooseCoverVideoPlayerController chooseCoverVideoPlayerControllerLLJLIL = this.q.LLJLIL();
        C0SBH c0sbh = this.q;
        if (c0sbh != null && c0sbh.getModel() != null) {
            this.q.getModel().getRecommendCoverTaskId();
        }
        ChooseVideoCoverView chooseVideoCoverView = this.c;
        this.q.getEditor().getDuration();
        Intrinsics.checkNotNullParameter(chooseVideoCoverView, "<this>");
        TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0SBN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int coverFrameCount = this.b.c.getCoverFrameCount();
                this.b.o = chooseCoverVideoPlayerControllerLLJLIL.LJI(coverFrameCount);
                int measuredHeight = this.b.c.getMeasuredHeight();
                int oneThumbWidth = (int) this.b.c.getOneThumbWidth();
                if (chooseCoverVideoPlayerControllerLLJLIL.LJFF()) {
                    final C05ML c05ml = new C05ML(oneThumbWidth, measuredHeight);
                    c05ml.d = this.b.q.getEditor().getDuration();
                    this.b.c.setAdapter(c05ml);
                    MvChooseCoverBitmapCreator mvChooseCoverBitmapCreator = new MvChooseCoverBitmapCreator();
                    mvChooseCoverBitmapCreator.setImgSize(oneThumbWidth, measuredHeight);
                    mvChooseCoverBitmapCreator.setFirstFrameBitmapLiveData(chooseCoverVideoPlayerControllerLLJLIL.LJIIIIZZ);
                    mvChooseCoverBitmapCreator.setFirstFrameVisibleLiveData(chooseCoverVideoPlayerControllerLLJLIL.LJIIIZ);
                    mvChooseCoverBitmapCreator.getBitmapList(this.b.getActivity(), this.b.q.getEditor(), coverFrameCount, new InterfaceC1234480i7X() { // from class: X.0SBO
                        @Override // X.InterfaceC1234480i7X
                        public final void LIZIZ(List list) {
                            c05ml.LLLLIL(list);
                        }
                    });
                    return;
                }
                VideoCoverAdapter videoCoverAdapter = new VideoCoverAdapter(this.b.o, oneThumbWidth, measuredHeight);
                videoCoverAdapter.h = this.b.q.getEditor().getDuration();
                this.b.c.setAdapter(videoCoverAdapter);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new C0SBD(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new C0SBI(this, model));
    }

    public final void vV(float f) {
        this.v = f;
        this.s = true;
        this.q.LLJLIL().LIZLLL(f);
        this.r = this.q.getEditor().getCurPosition();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("choose percent: ");
        sb.append(f);
        sb.append(" current timestamp position (ms): ");
        sb.append(this.r);
        C1G59.LJIILJJIL(c0ghi, "CoverTimeStamp", StringBuilderCache.release(sb));
        if (this.o != null) {
            QmiHandler.removeCallbacksAndMessages2(this.p, null);
            wV(f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.c = (ChooseVideoCoverView) ViewCompat.requireViewById(view, R.id.dkh);
        this.d = ViewCompat.requireViewById(view, R.id._s_res_0x7f0a0613);
        DmtTextView dmtTextView = (DmtTextView) ViewCompat.requireViewById(view, R.id._1xg_res_0x7f0ab573);
        this.e = dmtTextView;
        dmtTextView.getPaint().setFakeBoldText(true);
        this.f = ViewCompat.requireViewById(view, R.id._1xf_res_0x7f0ab572);
        this.h = (FrameLayout) ViewCompat.requireViewById(view, R.id._4j6_res_0x7f0ac641);
        this.j = (FrameLayout) ViewCompat.requireViewById(view, R.id.iwr);
        this.g = (ViewGroup) ViewCompat.requireViewById(view, R.id.hte);
        this.k = (ViewGroup) ViewCompat.requireViewById(view, R.id.vqf);
        this.f2151m = (FrameLayout) ViewCompat.requireViewById(view, R.id.dji);
        this.l = (FrameLayout) ViewCompat.requireViewById(view, R.id.iwp);
        this.n = (RoundedCornerMaskView) ViewCompat.requireViewById(view, R.id.djo);
        if (getActivity() instanceof AppCompatActivity) {
            String string = "video_post_page";
            if (getArguments() != null) {
                string = getArguments().getString("enter_from", "video_post_page");
            }
            C744080T0p c744080T0p = new C744080T0p(this.f2151m, this.l, this.j, string);
            c744080T0p.LJII = this.q.getModel().getCoverPublishModel().getEffectTextModel();
            c744080T0p.LJIIIIZZ = this.q.getModel().getEditReportModel();
            c744080T0p.LJIIIZ = this.q.getModel().getEditContextModel();
            c744080T0p.LJIIJ = this.q.getModel().getEditMusicModel().getUploadPath();
            String strLJIL = VideoPublishEditModelExtKt.LJIL(this.q.getModel());
            Intrinsics.checkNotNullParameter(strLJIL, "<set-?>");
            c744080T0p.LJIILL = strLJIL;
            c744080T0p.LJIILLIIL = Integer.valueOf(this.q.getModel().getEditImportModel().getMobMultiContent());
            c744080T0p.LJI = new AObjectS308S0100000_17(this, 26);
            CoverPublishModel coverPublishModel = this.q.getModel().getCoverPublishModel();
            if (coverPublishModel != null) {
                c744080T0p.LJIIJJI = coverPublishModel.getRecTitleList();
                c744080T0p.LJIIL = new AObjectS308S0100000_17(coverPublishModel, 27);
            }
            C2268221DjV.LIZ().LJJJLIIL().LIZ((AppCompatActivity) getActivity(), c744080T0p, getFragmentManager());
        }
        ViewCompat.setTranslationZ(ViewCompat.requireViewById(view, R.id._4qj_res_0x7f0ac743), Float.MAX_VALUE);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(ViewCompat.requireViewById(view, R.id._4qj_res_0x7f0ac743), new ATListenerS251S0000000_17(0));
        C1473905j4.LIZIZ(this.e);
        C1473905j4.LIZIZ(this.f);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0294, viewGroup, false);
    }
}
