package X;

import Y.ACListenerS72S0100000_35;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$pumpFrame$1;
import com.ixigua.create.publish.video.coverpick.other.HorizontalScrollContainer;
import com.ixigua.create.publish.video.coverpick.other.PickFrameHolder;
import com.ixigua.create.publish.video.coverpick.other.RatioRelativeLayout;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ixigua.create.publish.video.coverpick.view.CoverFrameScroller;
import com.ixigua.create.publish.video.coverpick.view.CoverFrameTrackLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import t.TimonTransmit;

/* renamed from: X.0w3Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770180w3Z extends AbstractC1778210wGW implements InterfaceC1770330w3o, WeakHandler.IHandler, InterfaceC1770420w3x {
    public CoverFrameScroller A;
    public HorizontalScrollContainer B;
    public RatioRelativeLayout C;
    public final WeakHandler D;
    public C1770210w3c E;
    public InterfaceC2150508Nw<Object> j;
    public VideoAttachment k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public C1770190w3a f3736m;
    public int n;
    public boolean o;
    public Bitmap p;
    public int q;
    public int r = -1;
    public RelativeLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ConstraintLayout f3737t;
    public LinearLayout u;
    public TextView v;
    public ImageView w;
    public TextView x;
    public PickFrameHolder y;
    public CoverFrameTrackLayout z;

    /* JADX WARN: Can't wrap try/catch for region: R(17:59|(3:61|(1:79)(1:65)|66)(4:80|(1:82)|236|265)|67|(3:69|(1:73)|74)|75|(1:77)|78|382|83|84|385|85|(1:87)|88|(4:90|(7:92|(4:95|(3:387|97|391)(1:390)|389|93)|388|98|(1:100)|101|(14:103|(2:106|104)|392|107|(4:110|(2:112|394)(2:114|395)|113|108)|393|115|(2:118|116)|396|119|(4:122|(2:124|398)(1:399)|125|120)|397|126|(18:136|(3:139|(1:414)(1:413)|137)|412|130|(3:132|(2:134|401)(1:402)|135)|400|142|(1:144)|145|(1:147)|148|(1:150)|151|(1:153)|154|(1:156)|157|(12:159|(1:163)|(1:167)|(1:171)|(1:173)(1:235)|174|(9:176|(1:178)|179|(1:181)|182|(2:(1:185)(1:234)|186)|187|(13:190|(1:192)|193|(4:195|(1:197)|198|(1:200))|201|(3:203|(1:232)(2:207|(1:231)(2:211|(1:213)))|214)(1:233)|215|(1:217)|(1:219)(1:230)|220|(1:407)(2:226|(2:228|404)(1:408))|229|188)|403)(2:277|(1:281))|282|(2:283|(2:285|(2:410|(1:1))(1:411))(1:409))|290|(4:294|(1:296)|297|(1:299))|288)(0))(15:130|(0)|400|142|(0)|145|(0)|148|(0)|151|(0)|154|(0)|157|(0)(0)))(0))|236|265)(3:237|(4:239|(1:276)(2:243|(1:245))|246|(2:267|(3:269|(1:273)|274)(1:275))(4:250|(1:252)(1:266)|253|(4:255|(1:261)|262|(1:264))(0)))|265)|289|265) */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0682 A[PHI: r4
      0x0682: PHI (r4v1 X.0w3f) = (r4v0 X.0w3f), (r4v0 X.0w3f), (r4v2 X.0w3f) binds: [B:247:0x0617, B:249:0x061b, B:254:0x064d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initViews() {
        /*
            Method dump skipped, instructions count: 2064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1770180w3Z.initViews():void");
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        PickFrameHolder pickFrameHolder = this.y;
        if (pickFrameHolder != null) {
            pickFrameHolder.LIZ();
        }
    }

    @Override // X.InterfaceC1770330w3o
    public final void onPrepared() {
        this.o = true;
        C1770190w3a c1770190w3a = this.f3736m;
        if (c1770190w3a != null) {
            TimonTransmit.android_view_View_post(c1770190w3a, new Runnable() { // from class: X.0w3Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1770180w3Z c1770180w3Z = this.a;
                    int i = c1770180w3Z.n;
                    C1770190w3a c1770190w3a2 = c1770180w3Z.f3736m;
                    if (c1770190w3a2 != null && c1770180w3Z.o) {
                        c1770190w3a2.LIZIZ(i);
                    }
                }
            });
        }
    }

    public C1770180w3Z() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "XGVideoCutFragment_<init>_mWeakHandler");
        this.D = weakHandler;
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1770240w3f c1770240w3f;
        VEEditor vEEditor;
        super.onDestroy();
        C1770190w3a c1770190w3a = this.f3736m;
        if (c1770190w3a != null && (c1770240w3f = c1770190w3a.a) != null) {
            Intrinsics.checkNotNull(c1770240w3f);
            C1761130voy c1761130voy = c1770240w3f.LIZ;
            if (c1761130voy != null && (vEEditor = c1761130voy.LIZ) != null) {
                vEEditor.destroy();
            }
            c1770190w3a.a = null;
        }
        Bitmap bitmap = this.p;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.p = null;
        C1770210w3c c1770210w3c = this.E;
        if (c1770210w3c != null) {
            C1770230w3e c1770230w3e = c1770210w3c.LIZIZ;
            if (c1770230w3e != null) {
                c1770230w3e.LIZIZ = null;
                c1770230w3e.LIZ = null;
            }
            c1770210w3c.LIZ = false;
        }
    }

    @Override // X.InterfaceC1770330w3o
    public final void onSeekComplete(int i) {
        this.r = i;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new XGVideoCutFragment$pumpFrame$1(this, false, i, null), 3, null);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null) {
            int i = message.what;
            if (i != 0) {
                if (i == 1) {
                    int i2 = this.n;
                    C1770190w3a c1770190w3a = this.f3736m;
                    if (c1770190w3a != null && this.o) {
                        c1770190w3a.LIZIZ(i2);
                        return;
                    }
                    return;
                }
                return;
            }
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            this.r = iIntValue;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new XGVideoCutFragment$pumpFrame$1(this, true, iIntValue, null), 3, null);
        }
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.k = (VideoAttachment) arguments.getParcelable("cover_pick_param_attach");
            this.l = arguments.getLong("upload_video_task_id");
            this.n = 0;
            VideoAttachment videoAttachment = this.k;
            if (videoAttachment != null) {
                this.n = videoAttachment.j;
                this.s = (RelativeLayout) findViewById(R.id._4ei_res_0x7f0ac55f);
                this.f3737t = (ConstraintLayout) findViewById(R.id._4eg_res_0x7f0ac55d);
                this.u = (LinearLayout) findViewById(R.id._4ej_res_0x7f0ac560);
                this.v = (TextView) findViewById(R.id.xo__res_0x7f0a9ad8);
                this.w = (ImageView) findViewById(R.id._4el_res_0x7f0ac562);
                this.x = (TextView) findViewById(R.id._4en_res_0x7f0ac564);
                this.z = (CoverFrameTrackLayout) findViewById(R.id._4bh_res_0x7f0ac4e5);
                this.A = (CoverFrameScroller) findViewById(R.id.e_1_res_0x7f0a26b2);
                this.B = (HorizontalScrollContainer) findViewById(R.id.e_0_res_0x7f0a26b1);
                this.C = (RatioRelativeLayout) findViewById(R.id._0h0_res_0x7f0aaca8);
                TextView textView = this.v;
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS72S0100000_35(this, 14));
                }
                initViews();
                return;
            }
        }
        finishActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d450e, viewGroup, false);
    }
}
