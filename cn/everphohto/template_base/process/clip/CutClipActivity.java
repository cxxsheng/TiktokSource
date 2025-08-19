package cn.everphohto.template_base.process.clip;

import X.AbstractBinderC1112620ewz;
import X.C0MDV;
import X.C0WQY;
import X.C1097210eY8;
import X.C1098160eZf;
import X.C1112480ewl;
import X.C1112500ewn;
import X.C1112560ewt;
import X.C1112570ewu;
import X.C1112610ewy;
import X.C1112680ex5;
import X.C1113830eyw;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19777612Jn;
import X.C333001Av;
import X.C724850SOq;
import X.C756850Tfk;
import X.InterfaceC1778690wHI;
import X.RunnableC1112470ewk;
import Y.ACListenerS551S0100000_25;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import cn.everphohto.template_base.process.clip.CutClipActivity;
import cn.everphohto.template_base.process.clip.CutClipActivity$onPlayProgress$1;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui_impl.process.clip.gesture.VideoEditorGestureLayout;
import com.ss.android.ugc.cut_ui_impl.process.clip.view.CenterMaskView;
import com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class CutClipActivity extends AppCompatActivity implements CoroutineScope {
    public NLEMediaSessionPublic e;
    public C1097210eY8 f;
    public MediaItem g;
    public int h;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractBinderC1112620ewz f5114m;
    public final C1112500ewn o;
    public final RunnableC1112470ewk p;
    public Map<Integer, View> a = new LinkedHashMap();
    public final CoroutineContext b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(C0MDV.LIZ);
    public final C1098160eZf c = new NLEEditorListener() { // from class: X.0eZf
        @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
        public final void onChanged() {
            CutClipActivity cutClipActivity;
            NLEMediaSessionPublic nLEMediaSessionPublic;
            try {
                if (this.LIZ.d.LJIIIZ() != null && (nLEMediaSessionPublic = (cutClipActivity = this.LIZ).e) != null) {
                    nLEMediaSessionPublic.LJIIIZ(cutClipActivity.d.LJIIIZ());
                }
            } catch (Throwable th) {
                C1113830eyw.LIZJ("CutClipActivity", "NLEEditor callback ", th);
            }
        }
    };
    public final NLEEditor d = new NLEEditor();
    public Point i = new Point(0, 0);
    public boolean j = true;
    public int n = -1;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    static {
        NLE.LIZ.LIZIZ(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        X3();
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.e;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
        }
        JobKt__JobKt.cancel$default(this.b, (CancellationException) null, 1, (Object) null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void LIZLLL() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.e;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).play();
        }
        this.j = true;
        ((ImageView) _$_findCachedViewById(R.id.mgv)).setVisibility(8);
    }

    public final boolean W3() {
        String str;
        MediaItem mediaItem = this.g;
        String str2 = null;
        if (mediaItem != null) {
            str = mediaItem.p;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && this.l) {
            return true;
        }
        MediaItem mediaItem2 = this.g;
        if (mediaItem2 != null) {
            str2 = mediaItem2.d;
        }
        if (Intrinsics.areEqual(str2, "align_video") && this.o.LJIJ) {
            return true;
        }
        return false;
    }

    public final void X3() {
        String str;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.e;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).pause();
        }
        this.j = false;
        MediaItem mediaItem = this.g;
        if (mediaItem != null) {
            str = mediaItem.p;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            ((ImageView) _$_findCachedViewById(R.id.mgv)).setVisibility(0);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.mgv)).setVisibility(8);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!W3()) {
            AbstractBinderC1112620ewz abstractBinderC1112620ewz = this.f5114m;
            if (abstractBinderC1112620ewz != null) {
                abstractBinderC1112620ewz.report(1021, String.valueOf(this.n), "0", null, null, null, null);
            }
            finish();
            return;
        }
        C19777612Jn c19777612Jn = C19777612Jn.LIZ;
        ACListenerS551S0100000_25 aCListenerS551S0100000_25 = new ACListenerS551S0100000_25(this, 0);
        c19777612Jn.getClass();
        C19777612Jn.LIZ(this, aCListenerS551S0100000_25);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0ewk] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0eZf] */
    public CutClipActivity() {
        C1112500ewn c1112500ewn = new C1112500ewn();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = this.j;
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        c1112500ewn.LIZIZ = new ALambdaS299S0300000_25(this, booleanRef, booleanRef2, 0);
        c1112500ewn.LIZ = new Function4<Boolean, Float, Float, Float, Unit>() { // from class: cn.everphohto.template_base.process.clip.CutClipActivity$areaClipHelper$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f, Float f2, Float f3) {
                boolean z;
                INLEPlayer iNLEPlayerLJIIIIZZ;
                boolean zBooleanValue = bool.booleanValue();
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                float fFloatValue3 = f3.floatValue();
                Ref.BooleanRef booleanRef3 = booleanRef2;
                if (!zBooleanValue && !booleanRef3.element) {
                    z = false;
                } else {
                    z = true;
                }
                booleanRef3.element = z;
                CutClipActivity cutClipActivity = this;
                cutClipActivity.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("moveVideo: ");
                sb.append(fFloatValue);
                sb.append(' ');
                sb.append(fFloatValue2);
                sb.append(", ");
                sb.append(fFloatValue3);
                C1113830eyw.LIZ("CutClipActivity", StringBuilderCache.release(sb));
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = cutClipActivity.d.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
                if (nLETimeSpaceNode != null) {
                    nLETimeSpaceNode.LJJIL(fFloatValue2);
                    nLETimeSpaceNode.LJJIZ(fFloatValue3);
                    nLETimeSpaceNode.LJJIJL(fFloatValue);
                }
                cutClipActivity.d.LIZJ();
                NLEMediaSessionPublic nLEMediaSessionPublic = cutClipActivity.e;
                if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                    ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).LLIL();
                }
                return Unit.INSTANCE;
            }
        };
        c1112500ewn.LIZJ = new ALambdaS299S0300000_25(this, booleanRef, booleanRef2, 1);
        this.o = c1112500ewn;
        this.p = new Runnable() { // from class: X.0ewk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CenterMaskView centerMaskView = (CenterMaskView) this.a._$_findCachedViewById(R.id.dv8);
                centerMaskView.LIZ(centerMaskView.k, 0);
            }
        };
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0ewi] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<MediaItem> arrayList;
        final MediaItem mediaItem;
        int iLIZ;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEResourceAV aVFile;
        int i;
        NLEResType nLEResType;
        long jLIZJ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        INLEPlayer iNLEPlayerLJIIIIZZ3;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        INLEPlayer iNLEPlayerLJIIIIZZ4;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = CutClipActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.d.addConsumer(this.c);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00e7);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060023);
        immersionBarWith.init();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        C1112560ewt c1112560ewtLIZ = C1112570ewu.LIZ(intent);
        if (c1112560ewtLIZ != null && (arrayList = c1112560ewtLIZ.LIZ) != null && !arrayList.isEmpty() && (mediaItem = arrayList.get(0)) != null) {
            this.g = mediaItem;
            this.f = MediaUtil.LIZ.LIZ(this, mediaItem.l);
            this.h = (int) mediaItem.f13791m;
            String str = mediaItem.p;
            Point point = new Point();
            getWindowManager().getDefaultDisplay().getSize(point);
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                point.y -= C0WQY.LIZ(240.0f);
                iLIZ = 0;
            } else {
                point.y = (point.y - C0WQY.LIZ(52.0f)) + C0WQY.LIZ(68.0f);
                iLIZ = C0WQY.LIZ(68.0f);
            }
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.j2m).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iLIZ;
            ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.dv__res_0x7f0a1d51).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = point.y;
            this.i = point;
            final MediaItem mediaItem2 = this.g;
            if (mediaItem2 != null) {
                ((ImageView) _$_findCachedViewById(R.id.mgv)).setVisibility(8);
                Point point2 = this.i;
                this.k = false;
                NLEMediaSessionPublic nLEMediaSessionPublic = this.e;
                if (nLEMediaSessionPublic == null) {
                    NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
                    nLEMediaConfig.LJIIZILJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this), "VEEditor").getAbsolutePath());
                    NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(nLEMediaConfig, (SurfaceView) _$_findCachedViewById(R.id.dv__res_0x7f0a1d51), null);
                    this.e = nLEMediaSessionPublicLIZ;
                    INLEPlayer iNLEPlayerLJIIIIZZ5 = nLEMediaSessionPublicLIZ.LJIIIIZZ();
                    if (iNLEPlayerLJIIIIZZ5 != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ5).P0(new INLEListenerCommon() { // from class: cn.everphohto.template_base.process.clip.CutClipActivity$initPlayer$1

                            @DebugMetadata(c = "cn.everphohto.template_base.process.clip.CutClipActivity$initPlayer$1$1", f = "CutClipActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                            /* renamed from: cn.everphohto.template_base.process.clip.CutClipActivity$initPlayer$1$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                public int label;
                                public final /* synthetic */ CutClipActivity this$0;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(CutClipActivity cutClipActivity, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.this$0 = cutClipActivity;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.this$0, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Point point;
                                    float fFloatValue;
                                    float fFloatValue2;
                                    float f;
                                    float f2;
                                    int iLIZ;
                                    int iLIZ2;
                                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    if (this.label == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        CutClipActivity cutClipActivity = this.this$0;
                                        if (!cutClipActivity.k) {
                                            cutClipActivity.k = true;
                                            MediaItem mediaItem = cutClipActivity.g;
                                            if (mediaItem != null) {
                                                cutClipActivity.Y3((int) mediaItem.f13791m, true);
                                                Point point2 = cutClipActivity.i;
                                                C1097210eY8 c1097210eY8 = cutClipActivity.f;
                                                if (c1097210eY8 != null) {
                                                    C1112500ewn c1112500ewn = cutClipActivity.o;
                                                    c1112500ewn.getClass();
                                                    Intrinsics.checkNotNullParameter(point2, "<set-?>");
                                                    c1112500ewn.LIZLLL = point2;
                                                    if (Intrinsics.areEqual(mediaItem.d, "align_canvas")) {
                                                        cutClipActivity._$_findCachedViewById(R.id.dv8).setVisibility(8);
                                                        int i = point2.x;
                                                        if (c1097210eY8.LIZIZ < c1097210eY8.LIZJ) {
                                                            iLIZ = C0WQY.LIZ(64.0f);
                                                        } else {
                                                            iLIZ = 0;
                                                        }
                                                        float f3 = (i - iLIZ) / c1097210eY8.LIZIZ;
                                                        int i2 = point2.y;
                                                        if (Intrinsics.areEqual(mediaItem.p, UGCMonitor.TYPE_VIDEO)) {
                                                            iLIZ2 = 0;
                                                        } else {
                                                            iLIZ2 = C0WQY.LIZ(216.0f);
                                                        }
                                                        float fMin = Math.min(f3, (i2 - iLIZ2) / c1097210eY8.LIZJ);
                                                        fFloatValue = c1097210eY8.LIZIZ * fMin;
                                                        fFloatValue2 = c1097210eY8.LIZJ * fMin;
                                                    } else {
                                                        cutClipActivity._$_findCachedViewById(R.id.dv8).setVisibility(0);
                                                        TimonTransmit.android_view_View_postDelayed(cutClipActivity._$_findCachedViewById(R.id.dv8), cutClipActivity.p, PageSessionHandleDelay.DEFAULT);
                                                        if (Intrinsics.areEqual(mediaItem.p, UGCMonitor.TYPE_VIDEO)) {
                                                            point = new Point(32, 24);
                                                        } else {
                                                            point = new Point(32, 108);
                                                        }
                                                        CenterMaskView centerMaskView = (CenterMaskView) cutClipActivity._$_findCachedViewById(R.id.dv8);
                                                        int i3 = mediaItem.i;
                                                        int i4 = mediaItem.j;
                                                        int i5 = point.x;
                                                        int i6 = point.y;
                                                        float width = centerMaskView.getWidth() - (C0WQY.LIZ(i5) * 2);
                                                        float f4 = i3;
                                                        float f5 = i4;
                                                        float fMin2 = Math.min(width / f4, (centerMaskView.getHeight() - (C0WQY.LIZ(i6) * 2)) / f5);
                                                        float f6 = f4 * fMin2;
                                                        float f7 = fMin2 * f5;
                                                        centerMaskView.l = false;
                                                        centerMaskView.e = (int) f6;
                                                        centerMaskView.f = (int) f7;
                                                        centerMaskView.invalidate();
                                                        Triple triple = new Triple(Float.valueOf(f7 / f5), Float.valueOf(f6), Float.valueOf(f7));
                                                        fFloatValue = ((Number) triple.getSecond()).floatValue();
                                                        fFloatValue2 = ((Number) triple.getThird()).floatValue();
                                                    }
                                                    C1112500ewn c1112500ewn2 = cutClipActivity.o;
                                                    String alignMode = mediaItem.d;
                                                    ItemCrop crop = mediaItem.o;
                                                    c1112500ewn2.getClass();
                                                    Intrinsics.checkNotNullParameter(alignMode, "alignMode");
                                                    Intrinsics.checkNotNullParameter(crop, "crop");
                                                    c1112500ewn2.LJIJI = alignMode;
                                                    int i7 = c1097210eY8.LIZIZ;
                                                    int i8 = c1097210eY8.LIZJ;
                                                    int i9 = c1097210eY8.LIZLLL;
                                                    if (i9 == 90 || i9 == 270) {
                                                        i8 = i7;
                                                        i7 = i8;
                                                    }
                                                    float f8 = i7;
                                                    float f9 = i8;
                                                    Point point3 = c1112500ewn2.LIZLLL;
                                                    float fMin3 = Math.min(point3.x / f8, point3.y / f9);
                                                    float f10 = f8 * fMin3;
                                                    float f11 = f9 * fMin3;
                                                    float fMax = Math.max(fFloatValue / f10, fFloatValue2 / f11);
                                                    c1112500ewn2.LJIIJ = fMax;
                                                    Point point4 = c1112500ewn2.LIZLLL;
                                                    float f12 = 1;
                                                    float f13 = fFloatValue - f12;
                                                    float f14 = fFloatValue2 - f12;
                                                    float f15 = 2;
                                                    float f16 = (point4.x - f13) / f15;
                                                    float f17 = (point4.y - f14) / f15;
                                                    c1112500ewn2.LJ.set(f16, f17, f13 + f16, f14 + f17);
                                                    C1113830eyw.LIZ("CutClipAreaHelper", Intrinsics.stringPlus(" init box rect is ", c1112500ewn2.LJ));
                                                    float f18 = f10 * fMax;
                                                    float f19 = f11 * fMax;
                                                    Point point5 = c1112500ewn2.LIZLLL;
                                                    float f20 = (point5.x - f18) / f15;
                                                    float f21 = (point5.y - f19) / f15;
                                                    c1112500ewn2.LJFF.set(f20, f21, f18 + f20, f19 + f21);
                                                    Point point6 = c1112500ewn2.LIZLLL;
                                                    if (c1112500ewn2.LJ.width() / c1112500ewn2.LJ.height() >= c1112500ewn2.LJFF.width() / c1112500ewn2.LJFF.height()) {
                                                        f = crop.c;
                                                        f2 = crop.a;
                                                    } else {
                                                        f = crop.d;
                                                        f2 = crop.b;
                                                    }
                                                    float f22 = 1.0f;
                                                    float f23 = 1.0f / (f - f2);
                                                    float f24 = 0.0f;
                                                    if (f23 != 0.0f && !Float.isInfinite(f23) && !Float.isNaN(f23)) {
                                                        f22 = f23;
                                                    }
                                                    c1112500ewn2.LJIILJJIL = f22;
                                                    c1112500ewn2.LJIIJJI = f22;
                                                    float fWidth = c1112500ewn2.LJ.width();
                                                    float f25 = crop.c;
                                                    float f26 = crop.a;
                                                    float f27 = ((fWidth / (f25 - f26)) * (0.5f - f26)) + c1112500ewn2.LJ.left;
                                                    c1112500ewn2.LJI = f27;
                                                    float fCenterX = (f27 - c1112500ewn2.LJFF.centerX()) / point6.x;
                                                    if (Float.isInfinite(fCenterX) || Float.isNaN(fCenterX)) {
                                                        fCenterX = 0.0f;
                                                    }
                                                    c1112500ewn2.LJIILL = fCenterX;
                                                    c1112500ewn2.LJIIL = fCenterX;
                                                    float fHeight = c1112500ewn2.LJ.height();
                                                    float f28 = crop.d;
                                                    float f29 = crop.b;
                                                    float f30 = ((fHeight / (f28 - f29)) * (0.5f - f29)) + c1112500ewn2.LJ.top;
                                                    c1112500ewn2.LJII = f30;
                                                    float fCenterY = (f30 - c1112500ewn2.LJFF.centerY()) / point6.y;
                                                    if (!Float.isInfinite(fCenterY) && !Float.isNaN(fCenterY)) {
                                                        f24 = fCenterY;
                                                    }
                                                    c1112500ewn2.LJIILLIIL = f24;
                                                    c1112500ewn2.LJIILIIL = f24;
                                                    c1112500ewn2.LIZ(true);
                                                    ((VideoEditorGestureLayout) cutClipActivity._$_findCachedViewById(R.id.hio)).setOnGestureListener(cutClipActivity.o.LJIJJ);
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            }

                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                            public final void LLIIIL(int i2, long j, float f, String str2) {
                                long j2;
                                if (i2 != 4098) {
                                    if (i2 == 4116) {
                                        CutClipActivity cutClipActivity = this.a;
                                        BuildersKt__Builders_commonKt.launch$default(cutClipActivity, null, null, new AnonymousClass1(cutClipActivity, null), 3, null);
                                        return;
                                    }
                                    return;
                                }
                                CutClipActivity cutClipActivity2 = this.a;
                                C1097210eY8 c1097210eY8 = cutClipActivity2.f;
                                if (c1097210eY8 != null) {
                                    j2 = c1097210eY8.LJ;
                                } else {
                                    j2 = 0;
                                }
                                BuildersKt__Builders_commonKt.launch$default(cutClipActivity2, null, null, new CutClipActivity$onPlayProgress$1(cutClipActivity2, j2, mediaItem2.k, null), 3, null);
                            }
                        });
                    }
                    NLEMediaSessionPublic nLEMediaSessionPublic2 = this.e;
                    if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ4 = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ4).W0(new INLEListenerVideoOutput() { // from class: X.0eZp
                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
                            public final void LLLILZLLLI(int i2, long j) {
                                long jLIZ = C724850SOq.LIZ(j);
                                CutClipActivity cutClipActivity = this.a;
                                long j2 = mediaItem2.k;
                                cutClipActivity.getClass();
                                BuildersKt__Builders_commonKt.launch$default(cutClipActivity, null, null, new CutClipActivity$onPlayProgress$1(cutClipActivity, jLIZ, j2, null), 3, null);
                            }
                        });
                    }
                    NLETrack nLETrack = new NLETrack();
                    nLETrack.LJJIIJ(0);
                    nLETrack.LJLIL(true);
                    NLETrackSlot nLETrackSlot = new NLETrackSlot();
                    nLETrackSlot.LJJIJLIJ(0L);
                    nLETrackSlot.LJJIJIL(0.0f);
                    nLETrackSlot.LJJIJL(0.0f);
                    nLETrackSlot.LJJIIZI(false);
                    nLETrackSlot.LJJIJ(false);
                    NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                    NLEResourceAV nLEResourceAV = new NLEResourceAV();
                    if (Intrinsics.areEqual(mediaItem2.p, UGCMonitor.TYPE_VIDEO)) {
                        nLEResType = NLEResType.VIDEO;
                    } else {
                        nLEResType = NLEResType.IMAGE;
                    }
                    nLEResourceAV.LJIJ(nLEResType);
                    nLEResourceAV.LJIILJJIL(mediaItem2.l);
                    C1097210eY8 c1097210eY8 = this.f;
                    if (c1097210eY8 != null) {
                        jLIZJ = C724850SOq.LIZIZ(c1097210eY8.LJ);
                    } else {
                        jLIZJ = C724850SOq.LIZJ(mediaItem2.k);
                    }
                    nLEResourceAV.LJIIJJI(jLIZJ);
                    nLESegmentVideo.setAVFile(nLEResourceAV);
                    nLESegmentVideo.setSpeed(1.0f);
                    nLESegmentVideo.setTimeClipEnd(nLESegmentVideo.getAVFile().getDuration());
                    NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
                    nLEStyCanvas.LJIJJ(NLECanvasType.COLOR);
                    nLEStyCanvas.LJIILLIIL(C333001Av.LIZ("#0E0F1A", -1));
                    nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
                    nLETrackSlot.LJLIIL(nLESegmentVideo);
                    nLETrack.LJJJJ(nLETrackSlot);
                    this.d.LJIIIZ().LJJJI(nLETrack);
                    this.d.LJIIIZ().LJJLIIJ(point2.x / point2.y);
                    this.d.LIZJ();
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f061582);
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = this.d.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
                    if (nLETrackSlot2 != null && (nLESegmentLJJLIIIJILLIZJL = nLETrackSlot2.LJJLIIIJILLIZJL()) != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null) {
                        NLEStyCanvas nLEStyCanvas2 = new NLEStyCanvas();
                        nLEStyCanvas2.LJIILLIIL(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        nLESegmentVideoDynamicCast.setCanvasStyle(nLEStyCanvas2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setBackgroundColor: videoSegment = ");
                        sb.append(nLESegmentVideoDynamicCast);
                        StringBuilderCache.release(sb);
                    }
                    this.d.LIZJ();
                    NLEMediaSessionPublic nLEMediaSessionPublic3 = this.e;
                    if (nLEMediaSessionPublic3 != null && (iNLEPlayerLJIIIIZZ3 = nLEMediaSessionPublic3.LJIIIIZZ()) != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ3).prepare();
                    }
                    NLEMediaSessionPublic nLEMediaSessionPublic4 = this.e;
                    if (nLEMediaSessionPublic4 != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic4.LJIIIIZZ()) != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).prepare();
                    }
                } else {
                    INLEPlayer iNLEPlayerLJIIIIZZ6 = nLEMediaSessionPublic.LJIIIIZZ();
                    if (iNLEPlayerLJIIIIZZ6 != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ6).stop();
                    }
                    this.d.LJIIIZ().LJJLIIJ(point2.x / point2.y);
                    ArrayList<NLETrack> arrayListLJJLIIIJL = this.d.LJIIIZ().LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (it.hasNext()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = it.next().LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                        while (it2.hasNext()) {
                            NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) it2.next().LJJLIIIJILLIZJL());
                            if (nLESegmentVideoDynamicCast2 != null && (aVFile = nLESegmentVideoDynamicCast2.getAVFile()) != null) {
                                aVFile.LJJIIJZLJL(mediaItem2.l);
                            }
                        }
                    }
                    this.d.LIZJ();
                    NLEMediaSessionPublic nLEMediaSessionPublic5 = this.e;
                    if (nLEMediaSessionPublic5 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic5.LJIIIIZZ()) != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).prepare();
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1ik_res_0x7f0ab318), new C1112480ewl(this));
                C1112680ex5.LIZ(_$_findCachedViewById(R.id.mgr), new ALambdaS856S0100000_25(this, 0));
                C1112680ex5.LIZ(_$_findCachedViewById(R.id.mgu), new ALambdaS856S0100000_25(this, 1));
                if (Intrinsics.areEqual(mediaItem.p, UGCMonitor.TYPE_PHOTO)) {
                    _$_findCachedViewById(R.id.n_2).setVisibility(8);
                    ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id._1ik_res_0x7f0ab318).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    layoutParams4.leftToLeft = 0;
                    layoutParams4.rightToRight = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = C0WQY.LIZ(40.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id._1ik_res_0x7f0ab318), layoutParams4);
                    _$_findCachedViewById(R.id._34a_res_0x7f0ac323).setBackgroundResource(R.drawable.__res_0x7f080c6e);
                    _$_findCachedViewById(R.id._34c_res_0x7f0ac325).setVisibility(4);
                } else {
                    _$_findCachedViewById(R.id.n_2).setVisibility(0);
                    ViewGroup.LayoutParams layoutParams5 = _$_findCachedViewById(R.id._1ik_res_0x7f0ab318).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                    layoutParams6.leftToLeft = -1;
                    layoutParams6.rightToRight = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = C0WQY.LIZ(16.0f);
                    ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = C0WQY.LIZ(144.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id._1ik_res_0x7f0ab318), layoutParams6);
                    final C1097210eY8 c1097210eY82 = this.f;
                    if (c1097210eY82 != null) {
                        ((SingleSelectFrameView) _$_findCachedViewById(R.id._0iw_res_0x7f0aaccc)).LIZIZ(mediaItem, new Point(c1097210eY82.LIZIZ, c1097210eY82.LIZJ), c1097210eY82.LJ, new InterfaceC1778690wHI() { // from class: X.0ewi
                            public boolean LIZ = true;
                            public boolean LIZIZ;

                            @Override // X.InterfaceC1778690wHI
                            public final void LIZIZ() {
                                this.LIZ = this.LIZJ.j;
                                this.LIZIZ = true;
                            }

                            @Override // X.InterfaceC1778690wHI
                            public final void LIZ(int i2) {
                                if (!this.LIZIZ) {
                                    return;
                                }
                                this.LIZIZ = false;
                                this.LIZJ.Y3(i2, this.LIZ);
                                CutClipActivity cutClipActivity = this.LIZJ;
                                MediaItem mediaItem3 = mediaItem;
                                C1097210eY8 c1097210eY83 = c1097210eY82;
                                cutClipActivity.getClass();
                                long j = mediaItem3.k;
                                long j2 = i2 + j;
                                long j3 = c1097210eY83.LJ;
                                if (j2 > j3) {
                                    i2 = (int) (j3 - j);
                                }
                                cutClipActivity.h = i2;
                                CutClipActivity cutClipActivity2 = this.LIZJ;
                                AbstractBinderC1112620ewz abstractBinderC1112620ewz = cutClipActivity2.f5114m;
                                if (abstractBinderC1112620ewz != null) {
                                    abstractBinderC1112620ewz.report(1018, String.valueOf(cutClipActivity2.n), null, null, null, null, null);
                                }
                            }

                            @Override // X.InterfaceC1778690wHI
                            public final void onScroll(int i2) {
                                INLEPlayer iNLEPlayerLJIIIIZZ7;
                                NLEMediaSessionPublic nLEMediaSessionPublic6 = this.LIZJ.e;
                                if (nLEMediaSessionPublic6 != null && (iNLEPlayerLJIIIIZZ7 = nLEMediaSessionPublic6.LJIIIIZZ()) != null) {
                                    ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ7).M0(C724850SOq.LIZIZ(i2), NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing);
                                }
                                CutClipActivity cutClipActivity = this.LIZJ;
                                MediaItem mediaItem3 = mediaItem;
                                C1097210eY8 c1097210eY83 = c1097210eY82;
                                cutClipActivity.getClass();
                                long j = mediaItem3.k;
                                long j2 = i2 + j;
                                long j3 = c1097210eY83.LJ;
                                if (j2 > j3) {
                                    i2 = (int) (j3 - j);
                                }
                                cutClipActivity.h = i2;
                                this.LIZJ.l = true;
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(_$_findCachedViewById(R.id._0iw_res_0x7f0aaccc).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ewj
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                if (this.a._$_findCachedViewById(R.id._0iw_res_0x7f0aaccc).getWidth() != 0) {
                                    ((SingleSelectFrameView) this.a._$_findCachedViewById(R.id._0iw_res_0x7f0aaccc)).LIZJ(mediaItem.f13791m / c1097210eY82.LJ);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a._$_findCachedViewById(R.id._0iw_res_0x7f0aaccc).getViewTreeObserver(), this);
                                }
                            }
                        });
                    }
                }
                String str2 = mediaItem.p;
                TextView textView = (TextView) _$_findCachedViewById(R.id._1ii_res_0x7f0ab316);
                if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_PHOTO)) {
                    i = R.string.__res_0x7f111feb;
                } else {
                    i = R.string.__res_0x7f111fec;
                }
                textView.setText(i);
                TextView textView2 = (TextView) _$_findCachedViewById(R.id._1io_res_0x7f0ab31c);
                Resources resources = getResources();
                String str3 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(mediaItem2.k / 1000)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView2.setText(resources.getString(R.string.__res_0x7f115eba, str3));
            }
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            this.f5114m = C1112610ewy.LIZ(intent2);
            this.n = getIntent().getIntExtra("click_pos", -1);
        }
    }

    public final void Y3(int i, final boolean z) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.e;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).R0(C724850SOq.LIZIZ(i), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: X.0eZj
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                public final void LIZ(int i2) {
                    INLEPlayer iNLEPlayerLJIIIIZZ2;
                    INLEPlayer iNLEPlayerLJIIIIZZ3;
                    if (i2 == 0 && z) {
                        NLEMediaSessionPublic nLEMediaSessionPublic2 = this.e;
                        if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ3 = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ3).play();
                            return;
                        }
                        return;
                    }
                    NLEMediaSessionPublic nLEMediaSessionPublic3 = this.e;
                    if (nLEMediaSessionPublic3 == null || (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic3.LJIIIIZZ()) == null) {
                        return;
                    }
                    ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).pause();
                }
            });
        }
        if (z) {
            ((ImageView) _$_findCachedViewById(R.id.mgv)).setVisibility(8);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CutClipActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        C1112560ewt c1112560ewtLIZ;
        ItemCrop itemCrop;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("CutClipActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1000 && i2 == -1 && intent != null && (c1112560ewtLIZ = C1112570ewu.LIZ(intent)) != null) {
            MediaItem mediaItem = c1112560ewtLIZ.LIZ.get(0);
            MediaItem mediaItem2 = c1112560ewtLIZ.LIZ.get(0);
            Intrinsics.checkNotNullExpressionValue(mediaItem2, "get(...)");
            MediaItem mediaItem3 = mediaItem2;
            float fCoerceAtLeast = 1.0f;
            if (!Intrinsics.areEqual("align_video", mediaItem3.d)) {
                itemCrop = new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f);
            } else {
                C1097210eY8 c1097210eY8LIZ = MediaUtil.LIZ.LIZ(this, mediaItem3.l);
                int i3 = c1097210eY8LIZ.LIZIZ;
                int i4 = c1097210eY8LIZ.LIZJ;
                int i5 = c1097210eY8LIZ.LIZLLL;
                if (i5 == 90 || i5 == 270) {
                    i4 = i3;
                    i3 = i4;
                }
                if (i3 > 0 && i4 > 0) {
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(mediaItem3.i / i3, mediaItem3.j / i4);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkScale: id=");
                sb.append(mediaItem3.a);
                sb.append(", videoSegment w/h=");
                sb.append(mediaItem3.i);
                sb.append('/');
                sb.append(mediaItem3.j);
                sb.append(", video w/h=");
                sb.append(i3);
                sb.append('/');
                sb.append(i4);
                sb.append(", scale=");
                sb.append(fCoerceAtLeast);
                C1113830eyw.LIZ("CutClipActivity", StringBuilderCache.release(sb));
                float f = i3 * fCoerceAtLeast;
                float f2 = f / 2.0f;
                float f3 = mediaItem3.i / 2.0f;
                float f4 = (f2 - f3) / f;
                float f5 = i4 * fCoerceAtLeast;
                float f6 = f5 / 2.0f;
                float f7 = mediaItem3.j / 2.0f;
                float f8 = (f6 - f7) / f5;
                float f9 = (f2 + f3) / f;
                float f10 = (f6 + f7) / f5;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkScale: id=");
                sb2.append(mediaItem3.a);
                sb2.append(", LUX=");
                sb2.append(f4);
                sb2.append(", LUY=");
                sb2.append(f8);
                sb2.append(", RDX=");
                sb2.append(f9);
                sb2.append(", RDY=");
                sb2.append(f10);
                C1113830eyw.LIZ("CutClipActivity", StringBuilderCache.release(sb2));
                itemCrop = new ItemCrop(f4, f8, f9, f10);
            }
            MediaItem mediaItemLIZ = MediaItem.LIZ(mediaItem, 0L, null, null, 0L, itemCrop, null, null, 1028095);
            Intent intent2 = new Intent();
            new C1112560ewt(new ArrayList(CollectionsKt__CollectionsJVMKt.listOf(mediaItemLIZ)), (ArrayList) null, 6).LIZ(intent2);
            setResult(-1, intent2);
            finish();
        }
        SceneContextTracker.pop(zPush);
    }
}
