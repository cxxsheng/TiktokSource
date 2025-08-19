package cn.everphohto.template_base.oldplayer;

import X.AbstractBinderC1099270ebS;
import X.AbstractBinderC1112620ewz;
import X.C0MDV;
import X.C1097740eYz;
import X.C1112410ewe;
import X.C1112560ewt;
import X.C1112570ewu;
import X.C1112610ewy;
import X.C1113650eye;
import X.C1113660eyf;
import X.C1113830eyw;
import X.C1377760lqd;
import X.C1787100wUr;
import X.C1787160wUx;
import X.C439880H6p;
import X.InterfaceC1099230ebO;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import cn.everphohto.template_base.oldplayer.CutPlayerActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsameconsumer.templatemodel.CanvasConfig;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.CutSameConsumer;
import com.bytedance.ies.nle.editor_jni.CutSameJNI;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.VectorOfVideoMaterial;
import com.bytedance.ies.nle.editor_jni.VideoMaterial;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.cut_ui.process.CutProcessInterface;
import com.ss.android.ugc.cut_ui_base.StickyHolderSurfaceView;
import com.ss.android.ugc.cut_ui_impl.core.TemplateService;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes19.dex */
public abstract class CutPlayerActivity extends AppCompatActivity implements CoroutineScope {
    public AbstractBinderC1112620ewz b;
    public INLEMediaSession e;
    public TemplateSource f;
    public CutSource g;
    public boolean h;
    public boolean i;
    public boolean j;
    public ArrayList<MediaItem> k;
    public ArrayList<TextItem> l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<MediaItem> f5113m;
    public final CoroutineContext a = C0MDV.LIZ.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    public final C1097740eYz c = new NLEEditorListener() { // from class: X.0eYz
        @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
        public final void onChanged() {
            CutPlayerActivity cutPlayerActivity;
            INLEMediaSession iNLEMediaSession;
            try {
                if (this.LIZ.d.LJIIIZ() != null && (iNLEMediaSession = (cutPlayerActivity = this.LIZ).e) != null) {
                    iNLEMediaSession.LJIIIZ(cutPlayerActivity.d.LJIIIZ());
                }
            } catch (Throwable th) {
                NLE nle = NLE.LIZ;
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener != null) {
                    LogLevel logLevel = LogLevel.LEVEL_DEBUG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NLEEditor callback : ");
                    sb.append(th);
                    nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
                }
            }
        }
    };
    public final NLEEditor d = new NLEEditor();

    public abstract StickyHolderSurfaceView X3();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        super.onPause();
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPause");
        INLEMediaSession iNLEMediaSession = this.e;
        if (iNLEMediaSession != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.pause();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onStop");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    static {
        NLE.LIZ.LIZIZ(false);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        NLE nle = NLE.LIZ;
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJ(new NLELoggerListener() { // from class: X.0eV9
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel, String str) {
                if (logLevel != null) {
                    int[] iArr = C1097790eZ4.LIZ;
                    logLevel.ordinal();
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        super.onDestroy();
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onDestroy");
        TemplateSource templateSource = this.f;
        if (templateSource != null) {
            templateSource.LLJJJIL();
        }
        this.f = null;
        INLEMediaSession iNLEMediaSession = this.e;
        if (iNLEMediaSession != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.destroy();
        }
    }

    public final void W3() {
        ArrayList<MediaItem> arrayList = this.k;
        INLEPlayer iNLEPlayerLJIIIIZZ = null;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<MediaItem> it = arrayList.iterator();
            while (it.hasNext()) {
                MediaItem next = it.next();
                if (Intrinsics.areEqual(next.LIZJ(), Uri.EMPTY)) {
                    arrayList2.add(next);
                }
            }
            if (!arrayList2.isEmpty()) {
                if (Y3(new ArrayList<>(arrayList2))) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CutPlayerActivity_checkDataOkOrNot");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0eZb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!this.a.isFinishing() && !this.a.isDestroyed()) {
                                this.a.getClass();
                            }
                        }
                    }, 400L);
                    return;
                }
                return;
            }
        }
        CutSource cutSource = this.g;
        Intrinsics.checkNotNull(cutSource);
        final ArrayList<MediaItem> arrayList3 = this.k;
        final ArrayList<TextItem> arrayList4 = this.l;
        INLEMediaSession iNLEMediaSession = this.e;
        if (iNLEMediaSession != null && iNLEMediaSession.LJIIIIZZ() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initTemplateWhileDataReady, nlePlayer=");
            INLEMediaSession iNLEMediaSession2 = this.e;
            if (iNLEMediaSession2 != null) {
                iNLEPlayerLJIIIIZZ = iNLEMediaSession2.LJIIIIZZ();
            }
            sb.append(iNLEPlayerLJIIIIZZ);
            StringBuilderCache.release(sb);
        } else {
            C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPlayerDataOk");
            SystemClock.uptimeMillis();
            Intrinsics.checkNotNull(X3());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initTemplateData : templateSource = ");
            sb2.append(this.f);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
            TemplateSource templateSource = this.f;
            if (templateSource != null) {
                SystemClock.uptimeMillis();
                SystemClock.uptimeMillis();
                Intent intent = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                AbstractBinderC1112620ewz abstractBinderC1112620ewzLIZ = C1112610ewy.LIZ(intent);
                if (abstractBinderC1112620ewzLIZ != null) {
                    abstractBinderC1112620ewzLIZ.report(1009, null, null, null, null, null, null);
                }
                templateSource.LLJJ(new C1112410ewe() { // from class: X.0ewd
                    @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onSuccess(TemplateModel templateModel) {
                    }
                });
                templateSource.LLJJJ();
            } else {
                final TemplateSource templateSource2 = new TemplateSource(this, cutSource, getIntent().getStringExtra("effect_region"), getIntent().getStringExtra("zip_md5"));
                this.f = templateSource2;
                templateSource2.LLJJJJLIIL(this.b);
                templateSource2.LLJJJJJIL(new C1787100wUr(new C1787160wUx(this, null)));
                templateSource2.LLJJ(new C1112410ewe() { // from class: X.0ewb
                    @Override // X.C1112410ewe, com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onPreSuccess(TemplateModel templateModel) {
                        CanvasConfig canvasConfigLIZ;
                        String strLIZIZ;
                        Long lValueOf;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("initTemplateData onPreSuccess mediaItem : ");
                        sb3.append(arrayList3);
                        C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("initTemplateData onPreSuccess textItem  : ");
                        sb4.append(arrayList4);
                        C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb4));
                        CutPlayerActivity cutPlayerActivity = this;
                        SystemClock.uptimeMillis();
                        cutPlayerActivity.getClass();
                        Long lValueOf2 = null;
                        if (templateModel != null) {
                            canvasConfigLIZ = templateModel.LIZ();
                        } else {
                            canvasConfigLIZ = null;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onPreSuccess: rentianzhu ratio: ");
                        if (canvasConfigLIZ != null) {
                            strLIZIZ = canvasConfigLIZ.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        sb5.append(strLIZIZ);
                        sb5.append(' ');
                        if (canvasConfigLIZ != null) {
                            canvasConfigLIZ.LIZ();
                            lValueOf = Long.valueOf(CanvasConfig.getWidthNative(canvasConfigLIZ.LIZ));
                        } else {
                            lValueOf = null;
                        }
                        sb5.append(lValueOf);
                        sb5.append(' ');
                        if (canvasConfigLIZ != null) {
                            canvasConfigLIZ.LIZ();
                            lValueOf2 = Long.valueOf(CanvasConfig.getHeightNative(canvasConfigLIZ.LIZ));
                        }
                        sb5.append(lValueOf2);
                        StringBuilderCache.release(sb5);
                        if (arrayList3 != null) {
                            TemplateSource templateSource3 = templateSource2;
                            List<VideoSegment> listLLJJIJIIJIL = templateSource3.LLJJIJIIJIL();
                            Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
                            templateSource3.LLJJLIIIJLLLLLLLZ(C1113650eye.LIZ(listLLJJIJIIJIL, arrayList3));
                        }
                        ArrayList<TextItem> arrayList5 = arrayList4;
                        if (arrayList5 != null) {
                            templateSource2.LLJJL(C1113650eye.LIZIZ(arrayList5));
                        }
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onSuccess(TemplateModel templateModel) {
                        INLEPlayer iNLEPlayerLJIIIIZZ2;
                        INLEPlayer iNLEPlayerLJIIIIZZ3;
                        C1113830eyw.LIZ("cutui.CutPlayerActivity", "initTemplateData onSuccess");
                        CutPlayerActivity cutPlayerActivity = this;
                        SystemClock.uptimeMillis();
                        cutPlayerActivity.getClass();
                        NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
                        nLEMediaConfig.LJIIZILJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this), "VEEditor").getAbsolutePath());
                        CutPlayerActivity cutPlayerActivity2 = this;
                        cutPlayerActivity2.e = C756850Tfk.LIZ(nLEMediaConfig, cutPlayerActivity2.X3(), null);
                        INLEMediaSession iNLEMediaSession3 = this.e;
                        if (iNLEMediaSession3 != null && (iNLEPlayerLJIIIIZZ3 = iNLEMediaSession3.LJIIIIZZ()) != null) {
                            final CutPlayerActivity cutPlayerActivity3 = this;
                            iNLEPlayerLJIIIIZZ3.P0(new INLEListenerCommon() { // from class: X.0ea8
                                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                                public final void LLIIIL(int i, long j, float f, String str) {
                                    INLEMediaSettings iNLEMediaSettingsLJFF;
                                    INLEPlayer iNLEPlayerLJIIIIZZ4;
                                    if (i == 4116) {
                                        INLEMediaSession iNLEMediaSession4 = cutPlayerActivity3.e;
                                        if (iNLEMediaSession4 != null && (iNLEPlayerLJIIIIZZ4 = iNLEMediaSession4.LJIIIIZZ()) != null) {
                                            iNLEPlayerLJIIIIZZ4.play();
                                        }
                                        INLEMediaSession iNLEMediaSession5 = cutPlayerActivity3.e;
                                        if (iNLEMediaSession5 != null && (iNLEMediaSettingsLJFF = iNLEMediaSession5.LJFF()) != null) {
                                            iNLEMediaSettingsLJFF.LJIIL(true);
                                        }
                                        cutPlayerActivity3.getClass();
                                        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPlayerPrepareOk");
                                        SystemClock.uptimeMillis();
                                    }
                                }
                            });
                        }
                        CutSameConsumer.LIZ(this.d.LJIIIZ(), templateModel);
                        NLEModel nLEModelLJIIIZ = this.d.LJIIIZ();
                        Iterator<VideoMaterial> it2 = new VectorOfVideoMaterial(CutSameJNI.CutSameConsumer_getVideoMaterials(NLEModel.LJJJJL(nLEModelLJIIIZ), nLEModelLJIIIZ), true).iterator();
                        while (it2.hasNext()) {
                            VideoMaterial next2 = it2.next();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("video material: ");
                            sb3.append(next2.LIZIZ());
                            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("video material: ");
                            sb4.append(next2.LIZJ());
                            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb4));
                        }
                        this.d.LIZJ();
                        INLEMediaSession iNLEMediaSession4 = this.e;
                        if (iNLEMediaSession4 != null && (iNLEPlayerLJIIIIZZ2 = iNLEMediaSession4.LJIIIIZZ()) != null) {
                            iNLEPlayerLJIIIIZZ2.prepare();
                        }
                    }

                    @Override // X.C1112410ewe, com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onError(int i, String str) {
                        C1113830eyw.LIZ("cutui.CutPlayerActivity", "initTemplateData onError");
                    }
                });
                templateSource2.LLJJJ();
            }
            C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPlayerInitOk");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    @DebugMetadata(c = "cn.everphohto.template_base.oldplayer.CutPlayerActivity$onCreate$5", f = "CutPlayerActivity.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.everphohto.template_base.oldplayer.CutPlayerActivity$onCreate$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CutSource $cutSource;
        public final /* synthetic */ AbstractBinderC1112620ewz $reporter;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(AbstractBinderC1112620ewz abstractBinderC1112620ewz, CutSource cutSource, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$reporter = abstractBinderC1112620ewz;
            this.$cutSource = cutSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CutPlayerActivity.this.new AnonymousClass5(this.$reporter, this.$cutSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CutPlayerActivity.this.getClass();
                C1377760lqd c1377760lqd = new C1377760lqd(CutPlayerActivity.this);
                this.label = 1;
                obj = c1377760lqd.LIZJ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            InterfaceC1099230ebO interfaceC1099230ebO = (InterfaceC1099230ebO) obj;
            if (interfaceC1099230ebO != null) {
                AbstractBinderC1112620ewz abstractBinderC1112620ewz = this.$reporter;
                CutSource cutSource = this.$cutSource;
                CutPlayerActivity cutPlayerActivity = CutPlayerActivity.this;
                interfaceC1099230ebO.LJIIZILJ(abstractBinderC1112620ewz);
                TemplateService.TemplateSourceBinder templateSourceBinderLLFII = interfaceC1099230ebO.LLFII(cutSource, cutPlayerActivity.getIntent().getStringExtra("zip_md5"));
                final WeakReference weakReference = new WeakReference(cutPlayerActivity);
                templateSourceBinderLLFII.LLJJ(new AbstractBinderC1099270ebS(weakReference) { // from class: X.0eZa
                    public final WeakReference<CutPlayerActivity> a;

                    {
                        Intrinsics.checkNotNullParameter(weakReference, "cutPlayer");
                        this.a = weakReference;
                    }

                    @Override // X.InterfaceC1113720eyl
                    public final void onProgress(float f) {
                        CutPlayerActivity cutPlayerActivity2 = this.a.get();
                        if (cutPlayerActivity2 == null) {
                            return;
                        }
                        cutPlayerActivity2.isFinishing();
                    }

                    @Override // X.InterfaceC1113720eyl
                    public final void onError(int i2, String str) {
                        CutPlayerActivity cutPlayerActivity2 = this.a.get();
                        if (cutPlayerActivity2 == null || cutPlayerActivity2.isFinishing()) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPrepareError : ");
                        sb.append(i2);
                        sb.append(", ");
                        sb.append(str);
                        C1113830eyw.LJ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                        cutPlayerActivity2.overridePendingTransition(0, 0);
                        cutPlayerActivity2.finish();
                    }

                    @Override // X.InterfaceC1113720eyl
                    public final void LJJJJLI(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
                        Integer numValueOf;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CutUiClient onSuccess ");
                        if (arrayList != null) {
                            numValueOf = Integer.valueOf(arrayList.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        StringBuilderCache.release(sb);
                        CutPlayerActivity cutPlayerActivity2 = this.a.get();
                        if (cutPlayerActivity2 == null || cutPlayerActivity2.isFinishing()) {
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPrepareSuccess : ");
                        sb2.append(arrayList);
                        sb2.append(", ");
                        sb2.append(arrayList2);
                        C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
                    }

                    @Override // X.InterfaceC1113720eyl
                    public final void LLILLL(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
                        Integer numValueOf;
                        ArrayList<MediaItem> arrayList3;
                        ArrayList<TextItem> arrayList4;
                        TextItem next;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CutUiClient onPreSuccess ");
                        if (arrayList != null) {
                            numValueOf = Integer.valueOf(arrayList.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        StringBuilderCache.release(sb);
                        CutPlayerActivity cutPlayerActivity2 = this.a.get();
                        if (cutPlayerActivity2 == null || cutPlayerActivity2.isFinishing()) {
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPreparePreSuccess : ");
                        sb2.append(arrayList);
                        sb2.append(", ");
                        sb2.append(arrayList2);
                        C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
                        if (arrayList != null) {
                            ArrayList arrayList5 = new ArrayList();
                            Iterator<MediaItem> it = arrayList.iterator();
                            while (it.hasNext()) {
                                MediaItem next2 = it.next();
                                if (next2.c) {
                                    arrayList5.add(next2);
                                }
                            }
                            arrayList3 = new ArrayList<>(arrayList5);
                        } else {
                            arrayList3 = null;
                        }
                        if (arrayList2 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            Iterator<TextItem> it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                TextItem next3 = it2.next();
                                if (next3.getMutable()) {
                                    arrayList6.add(next3);
                                }
                            }
                            arrayList4 = new ArrayList<>(arrayList6);
                        } else {
                            arrayList4 = null;
                        }
                        ArrayList<MediaItem> arrayList7 = cutPlayerActivity2.k;
                        if (arrayList3 != null && arrayList7 != null) {
                            cutPlayerActivity2.Z3(arrayList3, arrayList7);
                        }
                        cutPlayerActivity2.k = arrayList3;
                        ArrayList<TextItem> arrayList8 = cutPlayerActivity2.l;
                        if (arrayList4 != null && arrayList8 != null) {
                            Iterator<TextItem> it3 = arrayList4.iterator();
                            int i2 = 0;
                            while (it3.hasNext()) {
                                TextItem next4 = it3.next();
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                TextItem textItem = next4;
                                if (textItem.getMutable()) {
                                    Iterator<TextItem> it4 = arrayList8.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            next = it4.next();
                                            if (Intrinsics.areEqual(next.getMaterialId(), textItem.getMaterialId())) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    TextItem textItem2 = next;
                                    if (textItem2 != null) {
                                        TextItem textItem3 = arrayList4.get(i2);
                                        arrayList4.set(i2, textItem3.copy(textItem3.duration, textItem3.mutable, textItem3.materialId, textItem3.rotation, textItem3.targetStartTime, textItem2.getText()));
                                    }
                                }
                                i2 = i3;
                            }
                        }
                        cutPlayerActivity2.l = arrayList4;
                        if (!cutPlayerActivity2.j && !cutPlayerActivity2.i && !cutPlayerActivity2.h) {
                            cutPlayerActivity2.W3();
                        }
                    }
                });
                templateSourceBinderLLFII.LLJJI();
            }
            return Unit.INSTANCE;
        }
    }

    public final boolean Y3(ArrayList<MediaItem> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intent intentLIZ = CutProcessInterface.LIZ(this, new C1112560ewt(itemList, (ArrayList) null, 6), "com.ss.android.ugc.cut_ui.process.PICKER");
        if (intentLIZ != null) {
            intentLIZ.setPackage(getPackageName());
            intentLIZ.setClassName(getApplicationContext(), "com.ss.android.ugc.aweme.album.MvChoosePhotoActivity");
            intentLIZ.putExtra("picker_mode", "MULTI");
            intentLIZ.putExtra("template_type", "LV");
            intentLIZ.putExtras(getIntent());
            intentLIZ.addFlags(536870912);
            Intent intentLIZIZ = C439880H6p.LIZIZ(this, intentLIZ);
            if (intentLIZIZ != null) {
                this.i = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intentLIZIZ, 1000);
                return true;
            }
        }
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "can not launchPicker");
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        List listLIZ;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.d.addConsumer(this.c);
        overridePendingTransition(0, 0);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        AbstractBinderC1112620ewz abstractBinderC1112620ewzLIZ = C1112610ewy.LIZ(intent);
        this.b = abstractBinderC1112620ewzLIZ;
        CutSource cutSource = (CutSource) getIntent().getParcelableExtra("arg_cut_source");
        this.g = cutSource;
        if (cutSource == null) {
            finish();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate start : ");
        sb.append(cutSource);
        C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
        if (bundle != null) {
            ArrayList<MediaItem> parcelableArrayList = bundle.getParcelableArrayList("media_item_list");
            this.k = parcelableArrayList;
            ArrayList<TextItem> parcelableArrayList2 = bundle.getParcelableArrayList("text_item_list");
            this.l = parcelableArrayList2;
            this.i = bundle.getBoolean("hasLaunchPicker", false);
            this.j = bundle.getBoolean("hasLaunchNext", false);
            this.h = bundle.getBoolean("hasLaunchClip", false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCreate restore mediaItemList=");
            sb2.append(parcelableArrayList);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onCreate restore textItemList=");
            sb3.append(parcelableArrayList2);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onCreate restore hasLaunchPicker=");
            sb4.append(this.i);
            sb4.append(", hasLaunchNext=");
            sb4.append(this.j);
            sb4.append(", hasLaunchClip=");
            sb4.append(this.h);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb4));
        } else {
            if (abstractBinderC1112620ewzLIZ != null) {
                abstractBinderC1112620ewzLIZ.report(1001, cutSource.b.getDesc(), cutSource.a, null, null, null, null);
            }
            ArrayList<MediaItem> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("media_item_list");
            this.k = parcelableArrayListExtra;
            ArrayList<TextItem> parcelableArrayListExtra2 = getIntent().getParcelableArrayListExtra("text_item_list");
            this.l = parcelableArrayListExtra2;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onCreate init mediaItemList=");
            sb5.append(parcelableArrayListExtra);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("onCreate init textItemList=");
            sb6.append(parcelableArrayListExtra2);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb6));
        }
        if (bundle == null && (stringExtra = getIntent().getStringExtra("extra_opt")) != null && (listLIZ = C1113660eyf.LIZ(stringExtra)) != null && !listLIZ.isEmpty()) {
            Y3(C1113650eye.LIZLLL(listLIZ));
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass5(abstractBinderC1112620ewzLIZ, cutSource, null), 3, null);
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onCreate done");
    }

    public final void Z3(List<MediaItem> list, List<MediaItem> list2) {
        MediaItem next;
        int i = 0;
        for (MediaItem mediaItem : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MediaItem mediaItem2 = mediaItem;
            if (mediaItem2.c) {
                Iterator<MediaItem> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.a, mediaItem2.a)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MediaItem mediaItem3 = next;
                if (mediaItem3 != null) {
                    MediaItem mediaItem4 = list.get(i);
                    String str = mediaItem3.l;
                    String str2 = mediaItem3.q;
                    list.set(i, MediaItem.LIZ(mediaItem4, 0L, null, str, mediaItem3.f13791m, mediaItem3.o, mediaItem3.p, str2, 927743));
                }
            }
            i = i2;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        MediaItem mediaItem;
        C1112560ewt c1112560ewtLIZIZ;
        VideoMaterial next;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        ArrayList<MediaItem> arrayList;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        int i3 = 0;
        switch (i) {
            case 1000:
                this.i = false;
                if (i2 == -1 && intent != null) {
                    C1112560ewt c1112560ewtLIZ = C1112570ewu.LIZ(intent);
                    if (c1112560ewtLIZ != null) {
                        arrayList = c1112560ewtLIZ.LIZ;
                    } else {
                        arrayList = null;
                    }
                    ArrayList<MediaItem> arrayList2 = this.k;
                    if (arrayList != null && arrayList2 != null) {
                        Z3(arrayList2, arrayList);
                        ArrayList<MediaItem> arrayList3 = this.f5113m;
                        if (arrayList3 == null || arrayList3.isEmpty()) {
                            this.f5113m = new ArrayList<>(arrayList2);
                        }
                        W3();
                        break;
                    } else {
                        overridePendingTransition(0, 0);
                        finish();
                        break;
                    }
                } else {
                    overridePendingTransition(0, R.anim.abc_slide_out_bottom);
                    finish();
                    break;
                }
                break;
            case 1001:
                this.h = false;
                if (i2 == -1) {
                    if (intent != null && (c1112560ewtLIZIZ = CutProcessInterface.LIZIZ(intent)) != null && (!c1112560ewtLIZIZ.LIZ.isEmpty())) {
                        mediaItem = c1112560ewtLIZIZ.LIZ.get(0);
                        if (mediaItem != null) {
                            ArrayList<MediaItem> arrayList4 = this.k;
                            if (arrayList4 != null) {
                                Iterator<MediaItem> it = arrayList4.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (Intrinsics.areEqual(it.next().a, mediaItem.a)) {
                                            if (i3 != -1) {
                                                arrayList4.set(i3, MediaItem.LIZ(arrayList4.get(i3), 0L, null, mediaItem.l, mediaItem.f13791m, mediaItem.o, mediaItem.p, mediaItem.q, 927743));
                                                String str = mediaItem.a;
                                                NLEModel nLEModelLJIIIZ = this.d.LJIIIZ();
                                                VectorOfVideoMaterial vectorOfVideoMaterial = new VectorOfVideoMaterial(CutSameJNI.CutSameConsumer_getVideoMaterials(NLEModel.LJJJJL(nLEModelLJIIIZ), nLEModelLJIIIZ), true);
                                                Intrinsics.checkNotNull(vectorOfVideoMaterial);
                                                Iterator<VideoMaterial> it2 = vectorOfVideoMaterial.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        next = it2.next();
                                                        if (Intrinsics.areEqual(str, next.LIZIZ())) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                VideoMaterial videoMaterial = next;
                                                if (videoMaterial != null) {
                                                    videoMaterial.LJII(mediaItem.l);
                                                    videoMaterial.LJIIIIZZ(mediaItem.f13791m);
                                                    videoMaterial.LIZLLL(mediaItem.o.a);
                                                    videoMaterial.LJ(mediaItem.o.c);
                                                    videoMaterial.LJFF(mediaItem.o.d);
                                                    videoMaterial.LJI(mediaItem.o.b);
                                                    NLEModel nLEModelLJIIIZ2 = this.d.LJIIIZ();
                                                    CutSameJNI.CutSameConsumer_setVideoMaterial(NLEModel.LJJJJL(nLEModelLJIIIZ2), nLEModelLJIIIZ2, VideoMaterial.LIZ(videoMaterial), videoMaterial);
                                                }
                                                this.d.LIZJ();
                                                INLEMediaSession iNLEMediaSession = this.e;
                                                if (iNLEMediaSession != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
                                                    iNLEPlayerLJIIIIZZ.prepare();
                                                }
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("onPlayerMediaItemUpdate : ");
                                                sb.append(mediaItem);
                                                C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                                                W3();
                                            }
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                                C1113830eyw.LJ("cutui.CutPlayerActivity", "onActivityResult clip : invalid processItem");
                            } else {
                                C1113830eyw.LJ("cutui.CutPlayerActivity", "onActivityResult clip : currentList is null");
                            }
                        }
                    } else {
                        mediaItem = null;
                    }
                    C1113830eyw.LJ("cutui.CutPlayerActivity", "onActivityResult clip : processItem is null");
                } else {
                    C1113830eyw.LJ("cutui.CutPlayerActivity", "onActivityResult clip : cancel");
                    mediaItem = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onClipFinish : ");
                sb2.append(mediaItem);
                C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
                break;
            case 1002:
                this.j = false;
                if (i2 == -1) {
                    if (intent != null && intent.getBooleanExtra("arg_finish_template_player", false)) {
                        setResult(-1, intent);
                        finish();
                        break;
                    } else {
                        C1113830eyw.LIZLLL("cutui.CutPlayerActivity", "onActivityResult next : cancel");
                        W3();
                        break;
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onActivityResult next : ");
                    sb3.append(i2);
                    C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb3));
                    finish();
                    break;
                }
                break;
            default:
                super.onActivityResult(i, i2, intent);
                break;
        }
        SceneContextTracker.pop(zPush);
    }
}
