package X;

import X.C1ANJ;
import X.C697720RIh;
import Y.ACallableS403S0100000_16;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.ss.com.vboost.Status;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.cutvideo.DisplayVideoView;
import com.ss.android.ugc.aweme.services.cutvideo.ICutVideo;
import com.ss.android.ugc.aweme.services.cutvideo.ICutVideoListener;
import com.ss.android.ugc.aweme.services.cutvideo.ICutViewInternal;
import com.ss.android.ugc.aweme.services.cutvideo.IDisplayVideo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.cover.DisplayVideoViewProxy;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VEVideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS0S1202001_46;
import kotlin.jvm.internal.ALambdaS33S0100001_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181781AKf implements ICutVideo, ICutViewInternal {
    public Context a;
    public VEVideoEditView b;
    public TextView c;
    public CutMultiVideoViewModel d;
    public VEVideoCutterViewModel e;
    public VideoEditViewModel f;
    public DisplayVideoViewProxy g;
    public long j;
    public long k;

    /* renamed from: m, reason: collision with root package name */
    public final int f4563m;
    public ICutVideoListener n;
    public String h = "";
    public String i = "";
    public final C2181751AKc l = new C2181751AKc(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, null);

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutViewInternal
    public final ICutVideo getProxy() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutViewInternal
    public final void setProxy(ICutVideo proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }

    public C2181781AKf() {
        String str = ShortVideoConfig.LJJIIZI;
        this.f4563m = 3600000;
    }

    public final void LIZ() {
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[1];
        VEVideoEditView vEVideoEditView = this.b;
        TextView textView = null;
        if (vEVideoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
            vEVideoEditView = null;
        }
        objArr[0] = Float.valueOf(vEVideoEditView.getSelectedTime());
        String str = String.format(locale, "%.1f", Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Context context = this.a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getResources().getString(R.string.__res_0x7f115eba, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextView textView2 = this.c;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
        } else {
            textView = textView2;
        }
        textView.setText(string);
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutVideo
    public final void restore() {
        VEVideoEditView vEVideoEditView = this.b;
        if (vEVideoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
            vEVideoEditView = null;
        }
        vEVideoEditView.j.setStartX(vEVideoEditView.T2);
        vEVideoEditView.i.setStartX((vEVideoEditView.b - vEVideoEditView.T2) - C2182331AMi.LIZJ);
        vEVideoEditView.LJIILL((int) vEVideoEditView.j.getStartX(), (int) vEVideoEditView.i.getStartX());
        vEVideoEditView.getCurrentFrameRecyclerView().scrollBy(-vEVideoEditView.R, 0);
        vEVideoEditView.R = 0;
        vEVideoEditView.LJJIL();
        vEVideoEditView.LJIILIIL();
        vEVideoEditView.LJIIJJI();
        vEVideoEditView.LJIIJ();
        vEVideoEditView.g.k.setValue(null);
        vEVideoEditView.g.l.setValue(null);
        vEVideoEditView.g.j.setValue(null);
        vEVideoEditView.g.g.setValue(null);
    }

    /* JADX WARN: Type inference failed for: r3v16, types: [X.1AKg] */
    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutVideo
    public final void compile() {
        boolean zLIZLLL;
        Context context = this.a;
        VideoEditViewModel videoEditViewModel = null;
        Context context2 = null;
        Context context3 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Activity activityLIZJ = C703150RbK.LIZJ(context);
        if ((activityLIZJ != null && activityLIZJ.isFinishing()) || TextUtils.isEmpty(this.i)) {
            return;
        }
        DisplayVideoViewProxy displayVideoViewProxy = this.g;
        if (displayVideoViewProxy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayVideoView");
            displayVideoViewProxy = null;
        }
        long jLJ = displayVideoViewProxy.LIZIZ().LJ() + 5;
        long jLIZ = 0;
        if (jLJ < 0) {
            Context context4 = this.a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            Context context5 = this.a;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context2 = context5;
            }
            CreativeStyleToastFactory.LIZJ(context4, context2.getString(R.string.__res_0x7f11b725, Long.valueOf(0 / 1000)));
            return;
        }
        DisplayVideoViewProxy displayVideoViewProxy2 = this.g;
        if (displayVideoViewProxy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayVideoView");
            displayVideoViewProxy2 = null;
        }
        if (displayVideoViewProxy2.LIZIZ().LJ() > this.f4563m) {
            Context context6 = this.a;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context3 = context6;
            }
            CreativeStyleToastFactory.LIZJ(context3, C739390Ssg.LIZJ(R.string.__res_0x7f115eab));
            return;
        }
        DisplayVideoViewProxy displayVideoViewProxy3 = this.g;
        if (displayVideoViewProxy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayVideoView");
            displayVideoViewProxy3 = null;
        }
        VECutVideoPresenter vECutVideoPresenterLIZIZ = displayVideoViewProxy3.LIZIZ();
        VideoEditViewModel videoEditViewModel2 = this.f;
        if (videoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel2 = null;
        }
        VECutVideoPresenter.LJIIJJI(vECutVideoPresenterLIZIZ, 0, videoEditViewModel2.fl1().get(0).k, 0.0f, 0.0f, 0, 0, 120);
        DisplayVideoViewProxy displayVideoViewProxy4 = this.g;
        if (displayVideoViewProxy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayVideoView");
            displayVideoViewProxy4 = null;
        }
        final VECutVideoPresenter vECutVideoPresenterLIZIZ2 = displayVideoViewProxy4.LIZIZ();
        final String outputPath = this.i;
        final ?? r3 = new InterfaceC756550TfG() { // from class: X.1AKg
            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileDone() {
                ICutVideoListener iCutVideoListener = this.LIZ.n;
                if (iCutVideoListener != null) {
                    iCutVideoListener.onCompileDone();
                }
            }

            public final void LIZ(boolean z) {
                ICutVideoListener iCutVideoListener = this.LIZ.n;
                if (iCutVideoListener != null) {
                    iCutVideoListener.onStart();
                }
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileProgress(float f) {
                ICutVideoListener iCutVideoListener = this.LIZ.n;
                if (iCutVideoListener != null) {
                    iCutVideoListener.onCompileProgress(f);
                }
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileError(int i, int i2, float f, String str) {
                ICutVideoListener iCutVideoListener = this.LIZ.n;
                if (iCutVideoListener != null) {
                    iCutVideoListener.onCompileError(i, i2, f, str);
                }
            }
        };
        vECutVideoPresenterLIZIZ2.getClass();
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        if (!vECutVideoPresenterLIZIZ2.l) {
            C1G59.LIZJ(C1776250wDM.LIZIZ, "VECutVideo,return compile because of editor not init");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1ALG c1alg = vECutVideoPresenterLIZIZ2.f12379m;
        if (c1alg != null) {
            zLIZLLL = c1alg.LIZLLL();
        } else {
            zLIZLLL = false;
        }
        vECutVideoPresenterLIZIZ2.i = zLIZLLL;
        VEVideoCutterViewModel vEVideoCutterViewModel = vECutVideoPresenterLIZIZ2.q;
        if (vEVideoCutterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
            vEVideoCutterViewModel = null;
        }
        vEVideoCutterViewModel.Yk1(new C2181751AKc(2, true));
        C1ALG c1alg2 = vECutVideoPresenterLIZIZ2.f12379m;
        if (c1alg2 != null) {
            jLIZ = c1alg2.LIZ();
        }
        vECutVideoPresenterLIZIZ2.g = jLIZ;
        r3.LIZ(false);
        C1G59.LIZJ(C1776250wDM.LIZIZ, "VECutVideo,using normalImport strategy");
        VideoEditViewModel videoEditViewModel3 = vECutVideoPresenterLIZIZ2.r;
        if (videoEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
        } else {
            videoEditViewModel = videoEditViewModel3;
        }
        Task taskCallInBackground = Task.callInBackground(new ACallableS403S0100000_16(videoEditViewModel.bl1(), 4));
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        taskCallInBackground.continueWith(new Continuation() { // from class: X.1ALE
            @Override // bolts.Continuation
            public final Object then(Task task) {
                int iIntValue;
                Integer num;
                final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                VideoEditViewModel videoEditViewModel4 = vECutVideoPresenterLIZIZ2.r;
                if (videoEditViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                    videoEditViewModel4 = null;
                }
                List<VideoSegment> listBl1 = videoEditViewModel4.bl1();
                Intrinsics.checkNotNullExpressionValue(listBl1, "getOriginVideoList(...)");
                String str = outputPath;
                if (task != null && (num = (Integer) task.getResult()) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 30;
                }
                final C1ANJ c1anj = new C1ANJ(listBl1, str, null, -1, -1, iIntValue, false, null, 0, null, 32704);
                ASVEEditor aSVEEditor = vECutVideoPresenterLIZIZ2.n;
                if (aSVEEditor != null) {
                    aSVEEditor.LLJJIII().setSurfaceReDraw(true);
                }
                ASVEEditor aSVEEditor2 = vECutVideoPresenterLIZIZ2.n;
                if (aSVEEditor2 != null) {
                    aSVEEditor2.LJIJJLI(1);
                }
                VECutVideoPresenter vECutVideoPresenter = vECutVideoPresenterLIZIZ2;
                Status status = Status.BEGIN;
                vECutVideoPresenter.getClass();
                VECutVideoPresenter.LJIIJ(status);
                C697720RIh.LIZ(1, "encoding_video", "cut_video");
                final VECutVideoPresenter vECutVideoPresenter2 = vECutVideoPresenterLIZIZ2;
                C2181961AKx c2181961AKx = vECutVideoPresenter2.s;
                final long j = jCurrentTimeMillis;
                final InterfaceC756550TfG interfaceC756550TfG = r3;
                VEListener.VEEditorCompileListener vEEditorCompileListener = new VEListener.VEEditorCompileListener() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$compileCoverVideo$1$1
                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileDone() {
                        C697720RIh.LIZIZ(1, "encoding_video");
                        VECutVideoPresenter vECutVideoPresenter3 = vECutVideoPresenter2;
                        Status status2 = Status.END;
                        vECutVideoPresenter3.getClass();
                        VECutVideoPresenter.LJIIJ(status2);
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                        VECutVideoPresenter vECutVideoPresenter4 = vECutVideoPresenter2;
                        long j2 = jCurrentTimeMillis2;
                        C1ANJ c1anj2 = c1anj;
                        vECutVideoPresenter4.getClass();
                        VECutVideoPresenter.LJIIIIZZ(0, j2, jCurrentTimeMillis3, c1anj2, 0, "", -1, -1.0f);
                        VECutVideoPresenter vECutVideoPresenter5 = vECutVideoPresenter2;
                        ALambdaS571S0200000_46 aLambdaS571S0200000_46 = new ALambdaS571S0200000_46(interfaceC756550TfG, vECutVideoPresenter5, 91);
                        vECutVideoPresenter5.getClass();
                        VECutVideoPresenter.LIZJ(aLambdaS571S0200000_46);
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileProgress(float f) {
                        VECutVideoPresenter vECutVideoPresenter3 = vECutVideoPresenter2;
                        ALambdaS33S0100001_46 aLambdaS33S0100001_46 = new ALambdaS33S0100001_46(interfaceC756550TfG, f, 6);
                        vECutVideoPresenter3.getClass();
                        VECutVideoPresenter.LIZJ(aLambdaS33S0100001_46);
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileError(int i, int i2, float f, String str2) {
                        String str3;
                        VECutVideoPresenter vECutVideoPresenter3 = vECutVideoPresenter2;
                        Status status2 = Status.END;
                        vECutVideoPresenter3.getClass();
                        VECutVideoPresenter.LJIIJ(status2);
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                        VECutVideoPresenter vECutVideoPresenter4 = vECutVideoPresenter2;
                        long j2 = jCurrentTimeMillis2;
                        C1ANJ c1anj2 = c1anj;
                        if (str2 == null) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                        vECutVideoPresenter4.getClass();
                        VECutVideoPresenter.LJIIIIZZ(1, j2, jCurrentTimeMillis3, c1anj2, i, str3, i2, f);
                        VECutVideoPresenter vECutVideoPresenter5 = vECutVideoPresenter2;
                        ALambdaS0S1202001_46 aLambdaS0S1202001_46 = new ALambdaS0S1202001_46(interfaceC756550TfG, i, i2, f, str2, vECutVideoPresenter5, 2);
                        vECutVideoPresenter5.getClass();
                        VECutVideoPresenter.LIZJ(aLambdaS0S1202001_46);
                    }
                };
                c2181961AKx.getClass();
                C1ALD c1ald = c2181961AKx.LIZ;
                if (c1ald != null) {
                    c1ald.LIZJ(c1anj, vEEditorCompileListener);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutVideo
    public final void setListener(ICutVideoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutVideo
    public final void attachDisplayView(DisplayVideoView displayView) {
        Intrinsics.checkNotNullParameter(displayView, "displayView");
        IDisplayVideo proxy = displayView.getProxy();
        Intrinsics.checkNotNull(proxy, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.cut.cover.DisplayVideoViewProxy");
        this.g = (DisplayVideoViewProxy) proxy;
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutViewInternal
    public final void initInternal(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = context;
        Context context2 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d034f, null, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4a1_res_0x7f0ac4d1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (VEVideoEditView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1k3_res_0x7f0ab37c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context context3 = this.a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context3;
        this.d = (CutMultiVideoViewModel) ViewModelProviders.of(fragmentActivity).get(CutMultiVideoViewModel.class);
        this.e = (VEVideoCutterViewModel) ViewModelProviders.of(fragmentActivity).get(VEVideoCutterViewModel.class);
        this.f = (VideoEditViewModel) ViewModelProviders.of(fragmentActivity).get(VideoEditViewModel.class);
        if (!TextUtils.isEmpty(this.h)) {
            VEVideoEditView vEVideoEditView = this.b;
            if (vEVideoEditView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
                vEVideoEditView = null;
            }
            vEVideoEditView.setMaxVideoLength(this.k);
            VEVideoEditView vEVideoEditView2 = this.b;
            if (vEVideoEditView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
                vEVideoEditView2 = null;
            }
            vEVideoEditView2.setMinVideoLength(this.j);
            VEVideoEditView vEVideoEditView3 = this.b;
            if (vEVideoEditView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
                vEVideoEditView3 = null;
            }
            vEVideoEditView3.setExtractFramesInRoughMode(true);
            VEVideoEditView vEVideoEditView4 = this.b;
            if (vEVideoEditView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
                vEVideoEditView4 = null;
            }
            Context context4 = this.a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            Activity activityLIZJ = C703150RbK.LIZJ(context4);
            Intrinsics.checkNotNull(activityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity2 = (FragmentActivity) activityLIZJ;
            CutMultiVideoViewModel cutMultiVideoViewModel = this.d;
            if (cutMultiVideoViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                cutMultiVideoViewModel = null;
            }
            vEVideoEditView4.LJJIZ(fragmentActivity2, cutMultiVideoViewModel, this.h);
        }
        VideoEditViewModel videoEditViewModel = this.f;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        MutableLiveData<Boolean> mutableLiveData = videoEditViewModel.b;
        Context context5 = this.a;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context5 = null;
        }
        Activity activityLIZJ2 = C703150RbK.LIZJ(context5);
        Intrinsics.checkNotNull(activityLIZJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData.observe((ComponentActivity) activityLIZJ2, new AObjectS182S0100000_46(this, 186));
        VideoEditViewModel videoEditViewModel2 = this.f;
        if (videoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel2 = null;
        }
        MutableLiveData<Long> mutableLiveData2 = videoEditViewModel2.d;
        Context context6 = this.a;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context6 = null;
        }
        Activity activityLIZJ3 = C703150RbK.LIZJ(context6);
        Intrinsics.checkNotNull(activityLIZJ3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData2.observe((ComponentActivity) activityLIZJ3, new AObjectS182S0100000_46(this, 187));
        VideoEditViewModel videoEditViewModel3 = this.f;
        if (videoEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel3 = null;
        }
        MutableLiveData<Float> mutableLiveData3 = videoEditViewModel3.c;
        Context context7 = this.a;
        if (context7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context7 = null;
        }
        Activity activityLIZJ4 = C703150RbK.LIZJ(context7);
        Intrinsics.checkNotNull(activityLIZJ4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData3.observe((ComponentActivity) activityLIZJ4, new AObjectS182S0100000_46(this, 188));
        VideoEditViewModel videoEditViewModel4 = this.f;
        if (videoEditViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel4 = null;
        }
        MutableLiveData<Void> mutableLiveData4 = videoEditViewModel4.f;
        Context context8 = this.a;
        if (context8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context8 = null;
        }
        Activity activityLIZJ5 = C703150RbK.LIZJ(context8);
        Intrinsics.checkNotNull(activityLIZJ5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData4.observe((ComponentActivity) activityLIZJ5, new AObjectS182S0100000_46(this, 189));
        VideoEditViewModel videoEditViewModel5 = this.f;
        if (videoEditViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel5 = null;
        }
        MutableLiveData<Void> mutableLiveData5 = videoEditViewModel5.e;
        Context context9 = this.a;
        if (context9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context9 = null;
        }
        Activity activityLIZJ6 = C703150RbK.LIZJ(context9);
        Intrinsics.checkNotNull(activityLIZJ6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData5.observe((ComponentActivity) activityLIZJ6, new AObjectS182S0100000_46(this, BuildConfig.VERSION_CODE));
        VideoEditViewModel videoEditViewModel6 = this.f;
        if (videoEditViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel6 = null;
        }
        MutableLiveData<Void> mutableLiveData6 = videoEditViewModel6.g;
        Context context10 = this.a;
        if (context10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context10 = null;
        }
        Activity activityLIZJ7 = C703150RbK.LIZJ(context10);
        Intrinsics.checkNotNull(activityLIZJ7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData6.observe((ComponentActivity) activityLIZJ7, new AObjectS182S0100000_46(this, 191));
        VideoEditViewModel videoEditViewModel7 = this.f;
        if (videoEditViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel7 = null;
        }
        MutableLiveData<Void> mutableLiveData7 = videoEditViewModel7.j;
        Context context11 = this.a;
        if (context11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context11 = null;
        }
        Activity activityLIZJ8 = C703150RbK.LIZJ(context11);
        Intrinsics.checkNotNull(activityLIZJ8, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData7.observe((ComponentActivity) activityLIZJ8, new AObjectS182S0100000_46(this, 192));
        VideoEditViewModel videoEditViewModel8 = this.f;
        if (videoEditViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel8 = null;
        }
        MutableLiveData<Void> mutableLiveData8 = videoEditViewModel8.k;
        Context context12 = this.a;
        if (context12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context12 = null;
        }
        Activity activityLIZJ9 = C703150RbK.LIZJ(context12);
        Intrinsics.checkNotNull(activityLIZJ9, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData8.observe((ComponentActivity) activityLIZJ9, new AObjectS182S0100000_46(this, 193));
        VideoEditViewModel videoEditViewModel9 = this.f;
        if (videoEditViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel9 = null;
        }
        MutableLiveData<Void> mutableLiveData9 = videoEditViewModel9.l;
        Context context13 = this.a;
        if (context13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context13 = null;
        }
        Activity activityLIZJ10 = C703150RbK.LIZJ(context13);
        Intrinsics.checkNotNull(activityLIZJ10, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData9.observe((ComponentActivity) activityLIZJ10, new AObjectS182S0100000_46(this, 194));
        VideoEditViewModel videoEditViewModel10 = this.f;
        if (videoEditViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel10 = null;
        }
        MutableLiveData<Void> mutableLiveData10 = videoEditViewModel10.h;
        Context context14 = this.a;
        if (context14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context14 = null;
        }
        Activity activityLIZJ11 = C703150RbK.LIZJ(context14);
        Intrinsics.checkNotNull(activityLIZJ11, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData10.observe((ComponentActivity) activityLIZJ11, new AObjectS182S0100000_46(this, 184));
        VideoEditViewModel videoEditViewModel11 = this.f;
        if (videoEditViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel11 = null;
        }
        MutableLiveData<Void> mutableLiveData11 = videoEditViewModel11.i;
        Context context15 = this.a;
        if (context15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context2 = context15;
        }
        Activity activityLIZJ12 = C703150RbK.LIZJ(context2);
        Intrinsics.checkNotNull(activityLIZJ12, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData11.observe((ComponentActivity) activityLIZJ12, new AObjectS182S0100000_46(this, 185));
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutVideo
    public final void init(String inputPath, String outputPath, long j, long j2) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        this.h = inputPath;
        this.i = outputPath;
        this.j = j;
        this.k = j2;
    }
}
