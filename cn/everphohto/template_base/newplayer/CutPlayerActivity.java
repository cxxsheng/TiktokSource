package cn.everphohto.template_base.newplayer;

import X.AbstractBinderC1112620ewz;
import X.C0MDV;
import X.C1095240eUx;
import X.C1098140eZd;
import X.C1112560ewt;
import X.C1112570ewu;
import X.C1112610ewy;
import X.C1113650eye;
import X.C1113660eyf;
import X.C1113830eyw;
import X.C1787100wUr;
import X.C1787160wUx;
import X.C439880H6p;
import X.C756850Tfk;
import X.C762600Tp1;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import cn.everphohto.template_base.newplayer.CutPlayerActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.cut_android.NLEPrepareListener;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.TemplateSDK;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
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
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import t.TimonTransmit;

/* loaded from: classes19.dex */
public abstract class CutPlayerActivity extends AppCompatActivity implements CoroutineScope {
    public AbstractBinderC1112620ewz b;
    public NLEMediaSessionPublic e;
    public INLEPlayer f;
    public NLETemplateSource g;
    public NLETemplateModel h;
    public boolean i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f5111m;
    public long n;
    public CutSource o;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList<MediaItem> f5112t;
    public ArrayList<TextItem> u;
    public ArrayList<MediaItem> v;
    public final CoroutineContext a = C0MDV.LIZ.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    public final C1098140eZd c = new NLEEditorListener() { // from class: X.0eZd
        @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
        public final void onChanged() {
            CutPlayerActivity cutPlayerActivity;
            NLEMediaSessionPublic nLEMediaSessionPublic;
            try {
                if (this.LIZ.d.LJIIIZ() != null && (nLEMediaSessionPublic = (cutPlayerActivity = this.LIZ).e) != null) {
                    nLEMediaSessionPublic.LJIIIZ(cutPlayerActivity.d.LJIIIZ());
                }
            } catch (Throwable th) {
                C1113830eyw.LIZJ("cutui.CutPlayerActivity", "NLEEditor callback ", th);
            }
        }
    };
    public final NLEEditor d = new NLEEditor();
    public String p = "";

    public abstract StickyHolderSurfaceView X3();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        INLEPlayer iNLEPlayer;
        super.onResume();
        if (this.i && (iNLEPlayer = this.f) != null) {
            iNLEPlayer.play();
        }
    }

    static {
        TemplateSDK.LIZ.LIZ();
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJ(new NLELoggerListener() { // from class: X.0eV8
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel, String str) {
                if (logLevel != null) {
                    int[] iArr = C1097750eZ0.LIZ;
                    logLevel.ordinal();
                }
            }
        });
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onDestroy");
        NLETemplateSource nLETemplateSource = this.g;
        if (nLETemplateSource != null) {
            nLETemplateSource.LJFF();
        }
        this.g = null;
        INLEPlayer iNLEPlayer = this.f;
        if (iNLEPlayer != null) {
            iNLEPlayer.destroy();
        }
        this.f = null;
        C762600Tp1.LIZ = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        NLEPlayerState nLEPlayerStateState;
        super.onPause();
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPause");
        INLEPlayer iNLEPlayer = this.f;
        if (iNLEPlayer != null) {
            nLEPlayerStateState = iNLEPlayer.state();
        } else {
            nLEPlayerStateState = null;
        }
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            this.i = true;
            INLEPlayer iNLEPlayer2 = this.f;
            if (iNLEPlayer2 != null) {
                iNLEPlayer2.pause();
                return;
            }
            return;
        }
        this.i = false;
    }

    public final void Y3() {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        AbstractBinderC1112620ewz abstractBinderC1112620ewzLIZ = C1112610ewy.LIZ(intent);
        if (abstractBinderC1112620ewzLIZ != null) {
            abstractBinderC1112620ewzLIZ.report(1009, null, null, null, null, null, null);
        }
        NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
        nLEMediaConfig.LJIIZILJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this), "VEEditor").getAbsolutePath());
        NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(nLEMediaConfig, X3(), null);
        this.e = nLEMediaSessionPublicLIZ;
        INLEPlayer iNLEPlayerLJIIIIZZ = nLEMediaSessionPublicLIZ.LJIIIIZZ();
        if (iNLEPlayerLJIIIIZZ != null) {
            this.f = iNLEPlayerLJIIIIZZ;
            NLEPlayerPublic nLEPlayerPublic = (NLEPlayerPublic) iNLEPlayerLJIIIIZZ;
            nLEPlayerPublic.P0(new INLEListenerCommon() { // from class: X.0eaA
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                public final void LLIIIL(int i, long j, float f, String str) {
                    INLEMediaSettings iNLEMediaSettingsLJFF;
                    if (i == 4116) {
                        INLEPlayer iNLEPlayer = this.a.f;
                        if (iNLEPlayer != null) {
                            iNLEPlayer.play();
                        }
                        NLEMediaSessionPublic nLEMediaSessionPublic = this.a.e;
                        if (nLEMediaSessionPublic != null && (iNLEMediaSettingsLJFF = nLEMediaSessionPublic.LJFF()) != null) {
                            ((C1114540f05) iNLEMediaSettingsLJFF).LJIIL(true);
                        }
                        CutPlayerActivity cutPlayerActivity = this.a;
                        cutPlayerActivity.getClass();
                        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPlayerPrepareOk");
                        cutPlayerActivity.f5111m = SystemClock.uptimeMillis();
                    }
                }
            });
            nLEPlayerPublic.X0(new INLEListenerFirstFrame() { // from class: X.0ebT
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
                public final void LJIILLIIL() {
                    CutPlayerActivity cutPlayerActivity = this.a;
                    cutPlayerActivity.getClass();
                    C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPlayerFirstFrameOk");
                    cutPlayerActivity.n = SystemClock.uptimeMillis();
                    AbstractBinderC1112620ewz abstractBinderC1112620ewz = cutPlayerActivity.b;
                    if (abstractBinderC1112620ewz != null) {
                        abstractBinderC1112620ewz.report(1007, String.valueOf(cutPlayerActivity.k - cutPlayerActivity.j), String.valueOf(cutPlayerActivity.l - cutPlayerActivity.j), String.valueOf(cutPlayerActivity.f5111m - cutPlayerActivity.j), String.valueOf(cutPlayerActivity.n - cutPlayerActivity.j), null, null);
                    }
                }
            });
            nLEPlayerPublic.W0(new INLEListenerVideoOutput() { // from class: X.0ewf
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
                public final void LLLILZLLLI(int i, long j) {
                    this.a.getClass();
                }
            });
            nLEPlayerPublic.LJIILL = new INLEListenerPlayerStatus() { // from class: X.0ewc
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
                public final void onDestroy() {
                    this.a.getClass();
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
                public final void onPause() {
                    this.a.c4(false);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
                public final void onPlay() {
                    this.a.c4(true);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
                public final void onStop() {
                    this.a.c4(false);
                }
            };
        }
        TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0eXb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NLENode nLENodeDeepClone;
                CutPlayerActivity cutPlayerActivity = this.a;
                NLEEditor nLEEditor = cutPlayerActivity.d;
                NLETemplateModel nLETemplateModel = cutPlayerActivity.h;
                if (nLETemplateModel != null) {
                    nLENodeDeepClone = nLETemplateModel.deepClone();
                } else {
                    nLENodeDeepClone = null;
                }
                nLEEditor.LJIILLIIL(NLEModel.LJJJJ(nLENodeDeepClone));
                this.a.d.LIZJ();
                INLEPlayer iNLEPlayer = this.a.f;
                if (iNLEPlayer != null) {
                    iNLEPlayer.prepare();
                }
            }
        });
    }

    public final void W3() {
        ArrayList<MediaItem> arrayList = this.f5112t;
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
                if (Z3(new ArrayList<>(arrayList2))) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CutPlayerActivity_checkDataOkOrNot");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0eZc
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
        CutSource cutSource = this.o;
        Intrinsics.checkNotNull(cutSource);
        final ArrayList<MediaItem> arrayList3 = this.f5112t;
        final ArrayList<TextItem> arrayList4 = this.u;
        if (this.f == null) {
            C1113830eyw.LIZLLL("cutui.CutPlayerActivity", "initTemplateWhileDataReady");
            C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPlayerDataOk");
            this.j = SystemClock.uptimeMillis();
            Intrinsics.checkNotNull(X3());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initTemplateData : nleTemplateSource = ");
            sb.append(this.g);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
            if (this.g != null) {
                this.k = SystemClock.uptimeMillis();
                this.l = SystemClock.uptimeMillis();
                Y3();
            } else {
                NLETemplateSource nLETemplateSource = new NLETemplateSource(this, cutSource, this.p, 8);
                this.g = nLETemplateSource;
                nLETemplateSource.LJIIIZ(this.b);
                nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(this));
                nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(this, null)));
                nLETemplateSource.LIZ(new NLEPrepareListener() { // from class: X.0eZe
                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onProgress(float f, String str) {
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
                        this.LIZ.k = SystemClock.uptimeMillis();
                        if (nLETemplateModel != null) {
                            C1095240eUx.LIZJ(nLETemplateModel, this, arrayList3);
                            C1095240eUx.LIZLLL(nLETemplateModel, arrayList4);
                        }
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onSuccess(NLETemplateModel nLETemplateModel) {
                        this.LIZ.l = SystemClock.uptimeMillis();
                        CutPlayerActivity cutPlayerActivity = this.LIZ;
                        cutPlayerActivity.h = nLETemplateModel;
                        cutPlayerActivity.getClass();
                        this.LIZ.Y3();
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onError(int i, String str) {
                        C1113830eyw.LIZ("cutui.CutPlayerActivity", "initTemplateData onError");
                    }
                });
                nLETemplateSource.LJ();
            }
            C1113830eyw.LIZ("cutui.CutPlayerActivity", "onPlayerInitOk");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initTemplateWhileDataReady, nlePlayer=");
            sb2.append(this.f);
            C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    public final void c4(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerPlaying : ");
        sb.append(z);
        C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
    }

    @DebugMetadata(c = "cn.everphohto.template_base.newplayer.CutPlayerActivity$onCreate$5", f = "CutPlayerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.everphohto.template_base.newplayer.CutPlayerActivity$onCreate$5, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CutSource $cutSource;
        public final /* synthetic */ String $cutZipMd5;
        public final /* synthetic */ AbstractBinderC1112620ewz $reporter;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(CutSource cutSource, String str, AbstractBinderC1112620ewz abstractBinderC1112620ewz, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$cutSource = cutSource;
            this.$cutZipMd5 = str;
            this.$reporter = abstractBinderC1112620ewz;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CutPlayerActivity.this.new AnonymousClass5(this.$cutSource, this.$cutZipMd5, this.$reporter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CutPlayerActivity.this.getClass();
                NLETemplateSource nLETemplateSource = new NLETemplateSource(CutPlayerActivity.this, this.$cutSource, this.$cutZipMd5, 8);
                CutPlayerActivity cutPlayerActivity = CutPlayerActivity.this;
                AbstractBinderC1112620ewz abstractBinderC1112620ewz = this.$reporter;
                nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(cutPlayerActivity));
                nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(cutPlayerActivity, null)));
                final WeakReference weakReference = new WeakReference(cutPlayerActivity);
                nLETemplateSource.LIZ(new NLEPrepareListener(weakReference) { // from class: X.0eZZ
                    public final WeakReference<CutPlayerActivity> LIZ;

                    {
                        Intrinsics.checkNotNullParameter(weakReference, "cutPlayer");
                        this.LIZ = weakReference;
                    }

                    public final CutPlayerActivity LIZ(String str) {
                        CutPlayerActivity cutPlayerActivity2 = this.LIZ.get();
                        if (cutPlayerActivity2 != null && !cutPlayerActivity2.isFinishing() && !cutPlayerActivity2.isDestroyed()) {
                            return cutPlayerActivity2;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" skip because activity is finishing");
                        C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                        return null;
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onSuccess(NLETemplateModel nLETemplateModel) {
                        ArrayList<MediaItem> arrayListLIZ;
                        ArrayList<TextItem> arrayListLIZIZ = null;
                        if (nLETemplateModel != null) {
                            arrayListLIZ = C1095240eUx.LIZ(nLETemplateModel);
                            arrayListLIZIZ = C1095240eUx.LIZIZ(nLETemplateModel);
                        } else {
                            arrayListLIZ = null;
                        }
                        if (LIZ("onSuccess") != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPrepareSuccess : ");
                            sb.append(arrayListLIZ);
                            sb.append(", ");
                            sb.append(arrayListLIZIZ);
                            C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                        }
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
                        ArrayList<MediaItem> arrayListLIZ;
                        ArrayList<TextItem> arrayListLIZIZ;
                        ArrayList<MediaItem> arrayList;
                        ArrayList<TextItem> arrayList2;
                        TextItem next;
                        ArrayList<NLETrackSlot> arrayListLJLIIIL;
                        if (nLETemplateModel != null) {
                            arrayListLIZ = C1095240eUx.LIZ(nLETemplateModel);
                            arrayListLIZIZ = C1095240eUx.LIZIZ(nLETemplateModel);
                        } else {
                            arrayListLIZ = null;
                            arrayListLIZIZ = null;
                        }
                        CutPlayerActivity cutPlayerActivityLIZ = LIZ("onPreSuccess");
                        int i = 0;
                        if (cutPlayerActivityLIZ != null) {
                            if (nLETemplateModel == null || nLETemplateModel.LJLILLLLZI() == null) {
                                cutPlayerActivityLIZ.finish();
                            }
                            if (nLETemplateModel == null || (arrayListLJLIIIL = nLETemplateModel.LJLIIIL()) == null || arrayListLJLIIIL.isEmpty()) {
                                cutPlayerActivityLIZ.finish();
                            }
                        }
                        CutPlayerActivity cutPlayerActivityLIZ2 = LIZ("onPreSuccess");
                        if (cutPlayerActivityLIZ2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPreparePreSuccess : ");
                            sb.append(arrayListLIZ);
                            sb.append(", ");
                            sb.append(arrayListLIZIZ);
                            C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                            if (arrayListLIZ != null) {
                                ArrayList arrayList3 = new ArrayList();
                                Iterator<MediaItem> it = arrayListLIZ.iterator();
                                while (it.hasNext()) {
                                    MediaItem next2 = it.next();
                                    if (next2.c) {
                                        arrayList3.add(next2);
                                    }
                                }
                                arrayList = new ArrayList<>(arrayList3);
                            } else {
                                arrayList = null;
                            }
                            if (arrayListLIZIZ != null) {
                                ArrayList arrayList4 = new ArrayList();
                                Iterator<TextItem> it2 = arrayListLIZIZ.iterator();
                                while (it2.hasNext()) {
                                    TextItem next3 = it2.next();
                                    if (next3.getMutable()) {
                                        arrayList4.add(next3);
                                    }
                                }
                                arrayList2 = new ArrayList<>(arrayList4);
                            } else {
                                arrayList2 = null;
                            }
                            ArrayList<MediaItem> arrayList5 = cutPlayerActivityLIZ2.f5112t;
                            if (arrayList != null && arrayList5 != null) {
                                cutPlayerActivityLIZ2.a4(arrayList, arrayList5);
                            }
                            cutPlayerActivityLIZ2.f5112t = arrayList;
                            ArrayList<TextItem> arrayList6 = cutPlayerActivityLIZ2.u;
                            if (arrayList2 != null && arrayList6 != null) {
                                Iterator<TextItem> it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    TextItem next4 = it3.next();
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    TextItem textItem = next4;
                                    if (textItem.getMutable()) {
                                        Iterator<TextItem> it4 = arrayList6.iterator();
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
                                            TextItem textItem3 = arrayList2.get(i);
                                            arrayList2.set(i, textItem3.copy(textItem3.duration, textItem3.mutable, textItem3.materialId, textItem3.rotation, textItem3.targetStartTime, textItem2.getText()));
                                        }
                                    }
                                    i = i2;
                                }
                            }
                            cutPlayerActivityLIZ2.u = arrayList2;
                            if (!cutPlayerActivityLIZ2.s && !cutPlayerActivityLIZ2.r && !cutPlayerActivityLIZ2.q) {
                                cutPlayerActivityLIZ2.W3();
                            }
                        }
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onProgress(float f, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CutUiClient onProgress ");
                        sb.append(f);
                        C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                        LIZ("onProgress");
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onError(int i, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CutUiClient onError ");
                        sb.append(i);
                        sb.append(", ");
                        sb.append(str);
                        C1113830eyw.LIZIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                        CutPlayerActivity cutPlayerActivityLIZ = LIZ("onError");
                        if (cutPlayerActivityLIZ != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onPrepareError : ");
                            sb2.append(i);
                            sb2.append(", ");
                            sb2.append(str);
                            C1113830eyw.LIZIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
                            cutPlayerActivityLIZ.overridePendingTransition(0, 0);
                            cutPlayerActivityLIZ.finish();
                        }
                    }
                });
                nLETemplateSource.LJIIIZ(abstractBinderC1112620ewz);
                nLETemplateSource.LJ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final boolean Z3(ArrayList<MediaItem> arrayList) {
        Intent intentLIZ = CutProcessInterface.LIZ(this, new C1112560ewt(arrayList, (ArrayList) null, 6), "com.ss.android.ugc.cut_ui.process.PICKER");
        if (intentLIZ != null) {
            intentLIZ.setPackage(getPackageName());
            intentLIZ.putExtra("picker_mode", "MULTI");
            intentLIZ.putExtra("zip_md5", this.p);
            intentLIZ.putExtra("template_type", "NLE");
            intentLIZ.putExtras(getIntent());
            intentLIZ.addFlags(536870912);
            Intent intentLIZIZ = C439880H6p.LIZIZ(this, intentLIZ);
            if (intentLIZIZ != null) {
                this.r = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intentLIZIZ, 1000);
                return true;
            }
        }
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "can not launchPicker");
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        List listLIZ;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.d.addConsumer(this.c);
        C762600Tp1.LIZ = true;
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
        this.o = cutSource;
        String stringExtra = getIntent().getStringExtra("zip_md5");
        this.p = stringExtra;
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
            this.f5112t = parcelableArrayList;
            ArrayList<TextItem> parcelableArrayList2 = bundle.getParcelableArrayList("text_item_list");
            this.u = parcelableArrayList2;
            this.r = bundle.getBoolean("hasLaunchPicker", false);
            this.s = bundle.getBoolean("hasLaunchNext", false);
            this.q = bundle.getBoolean("hasLaunchClip", false);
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
            sb4.append(this.r);
            sb4.append(", hasLaunchNext=");
            sb4.append(this.s);
            sb4.append(", hasLaunchClip=");
            sb4.append(this.q);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb4));
        } else {
            if (abstractBinderC1112620ewzLIZ != null) {
                abstractBinderC1112620ewzLIZ.report(1001, cutSource.b.getDesc(), cutSource.a, null, null, null, null);
            }
            ArrayList<MediaItem> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("media_item_list");
            this.f5112t = parcelableArrayListExtra;
            ArrayList<TextItem> parcelableArrayListExtra2 = getIntent().getParcelableArrayListExtra("text_item_list");
            this.u = parcelableArrayListExtra2;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onCreate init mediaItemList=");
            sb5.append(parcelableArrayListExtra);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("onCreate init textItemList=");
            sb6.append(parcelableArrayListExtra2);
            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb6));
            String stringExtra2 = getIntent().getStringExtra("extra_opt");
            if (stringExtra2 != null && (listLIZ = C1113660eyf.LIZ(stringExtra2)) != null && !listLIZ.isEmpty()) {
                Z3(C1113650eye.LIZLLL(listLIZ));
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass5(cutSource, stringExtra, abstractBinderC1112620ewzLIZ, null), 3, null);
        C1113830eyw.LIZ("cutui.CutPlayerActivity", "onCreate done");
    }

    public final void a4(List<MediaItem> list, List<MediaItem> list2) {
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
        long j;
        C1112560ewt c1112560ewtLIZIZ;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        MediaItem mediaItem = null;
        ArrayList<MediaItem> arrayList = null;
        mediaItem = null;
        mediaItem = null;
        mediaItem = null;
        int i3 = 0;
        switch (i) {
            case 1000:
                this.r = false;
                if (i2 == -1 && intent != null) {
                    C1112560ewt c1112560ewtLIZ = C1112570ewu.LIZ(intent);
                    if (c1112560ewtLIZ != null) {
                        arrayList = c1112560ewtLIZ.LIZ;
                    }
                    ArrayList<MediaItem> arrayList2 = this.f5112t;
                    if (arrayList != null && arrayList2 != null) {
                        a4(arrayList2, arrayList);
                        ArrayList<MediaItem> arrayList3 = this.v;
                        if (arrayList3 == null || arrayList3.isEmpty()) {
                            this.v = new ArrayList<>(arrayList2);
                        }
                        W3();
                        break;
                    } else {
                        C1113830eyw.LIZLLL("cutui.CutPlayerActivity", "onActivityResult picker : invalid data");
                        overridePendingTransition(0, 0);
                        finish();
                        break;
                    }
                } else {
                    C1113830eyw.LIZLLL("cutui.CutPlayerActivity", "onActivityResult picker : cancel");
                    overridePendingTransition(0, R.anim.abc_slide_out_bottom);
                    finish();
                    break;
                }
                break;
            case 1001:
                this.q = false;
                if (i2 == -1) {
                    if (intent != null && (c1112560ewtLIZIZ = CutProcessInterface.LIZIZ(intent)) != null && (!c1112560ewtLIZIZ.LIZ.isEmpty()) && (mediaItem = c1112560ewtLIZIZ.LIZ.get(0)) != null) {
                        ArrayList<MediaItem> arrayList4 = this.f5112t;
                        if (arrayList4 != null) {
                            Iterator<MediaItem> it = arrayList4.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (Intrinsics.areEqual(it.next().a, mediaItem.a)) {
                                        if (i3 != -1) {
                                            arrayList4.set(i3, MediaItem.LIZ(arrayList4.get(i3), 0L, null, mediaItem.l, mediaItem.f13791m, mediaItem.o, mediaItem.p, mediaItem.q, 927743));
                                            NLETemplateModel nLETemplateModel = this.h;
                                            if (nLETemplateModel != null) {
                                                C1095240eUx.LJ(nLETemplateModel, this, mediaItem);
                                            }
                                            this.d.LJIILLIIL(this.h);
                                            this.d.LIZJ();
                                            INLEPlayer iNLEPlayer = this.f;
                                            if (iNLEPlayer != null) {
                                                iNLEPlayer.prepare();
                                            }
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("onPlayerMediaItemUpdate : ");
                                            sb.append(mediaItem);
                                            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb));
                                            W3();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("onActivityResult clip : ");
                                            sb2.append(arrayList4.get(i3));
                                            C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb2));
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
                    } else {
                        C1113830eyw.LJ("cutui.CutPlayerActivity", "onActivityResult clip : processItem is null");
                    }
                } else {
                    C1113830eyw.LJ("cutui.CutPlayerActivity", "onActivityResult clip : cancel");
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onClipFinish : ");
                sb3.append(mediaItem);
                C1113830eyw.LIZ("cutui.CutPlayerActivity", StringBuilderCache.release(sb3));
                if (mediaItem != null) {
                    j = mediaItem.b;
                } else {
                    j = 0;
                }
                INLEPlayer iNLEPlayer2 = this.f;
                if (iNLEPlayer2 != null) {
                    iNLEPlayer2.R0(j * 1000, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: X.0ea9
                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                        public final void LIZ(int i4) {
                            INLEPlayer iNLEPlayer3;
                            if (i4 == 0 && (iNLEPlayer3 = this.LIZ.f) != null) {
                                iNLEPlayer3.play();
                            }
                        }
                    });
                    break;
                }
                break;
            case 1002:
                this.s = false;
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
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onActivityResult next : ");
                    sb4.append(i2);
                    C1113830eyw.LIZLLL("cutui.CutPlayerActivity", StringBuilderCache.release(sb4));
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
