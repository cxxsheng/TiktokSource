package cn.everphohto.template_base.process.compress;

import X.C1113830eyw;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1787100wUr;
import X.C1787160wUx;
import android.view.KeyEvent;
import cn.everphohto.template_base.process.compress.NLECutCompressActivity;
import cn.everphohto.template_base.widget.DmtCancelableProgressDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.cutsame.cut_android.NLEPrepareListener;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes19.dex */
public class NLECutCompressActivity extends CutCompressActivity {
    public NLETemplateSource o;

    @Override // cn.everphohto.template_base.process.compress.CutCompressActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        DmtCancelableProgressDialog dmtCancelableProgressDialog = this.d;
        if (dmtCancelableProgressDialog != null) {
            dmtCancelableProgressDialog.dismiss();
        }
        NLETemplateSource nLETemplateSource = this.o;
        if (nLETemplateSource != null) {
            nLETemplateSource.LJFF();
        }
        super.onDestroy();
    }

    @Override // cn.everphohto.template_base.process.compress.CutCompressActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // cn.everphohto.template_base.process.compress.CutCompressActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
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

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // cn.everphohto.template_base.process.compress.CutCompressActivity
    public final Object Y3(CutSource cutSource, String str, Continuation<? super Triple<? extends ArrayList<MediaItem>, ? extends ArrayList<TextItem>, ? extends NLETemplateModel>> continuation) {
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("media_item_list");
        ArrayList parcelableArrayListExtra2 = getIntent().getParcelableArrayListExtra("text_item_list");
        if (parcelableArrayListExtra != null) {
            return new Triple(parcelableArrayListExtra, parcelableArrayListExtra2, null);
        }
        C1113830eyw.LIZ("cutui.CompressNLE", "start prepare nle template source");
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        NLETemplateSource nLETemplateSource = new NLETemplateSource(this, cutSource, str, 8);
        nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(this));
        nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(this, null)));
        nLETemplateSource.LIZ(new NLEPrepareListener() { // from class: X.0eao
            @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
            public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
                if (nLETemplateModel != null) {
                    NLECutCompressActivity nLECutCompressActivity = this.LIZ;
                    nLECutCompressActivity.k = (int) nLETemplateModel.LJLIL().LIZJ();
                    nLECutCompressActivity.l = (int) nLETemplateModel.LJLIL().LIZIZ();
                    nLECutCompressActivity.j = "original";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPreSuccess: templateWidth = ");
                    sb.append(nLECutCompressActivity.k);
                    sb.append(",templateHeight = ");
                    sb.append(nLECutCompressActivity.l);
                    sb.append(",templateAspectRatio = ");
                    sb.append(nLECutCompressActivity.j);
                    C1113830eyw.LIZ("cutui.CompressNLE", StringBuilderCache.release(sb));
                }
            }

            @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
            public final void onSuccess(NLETemplateModel nLETemplateModel) {
                C1113830eyw.LIZ("cutui.CompressNLE", "waitSourcePrepare[] onSuccess : waitSource ");
                NLECutCompressActivity nLECutCompressActivity = this.LIZ;
                nLECutCompressActivity.X3((int) (nLECutCompressActivity.b * 100));
                if (cancellableContinuationImpl.isActive() && nLETemplateModel != null) {
                    ArrayList<MediaItem> arrayListLIZ = C1095240eUx.LIZ(nLETemplateModel);
                    ArrayList<TextItem> arrayListLIZIZ = C1095240eUx.LIZIZ(nLETemplateModel);
                    C1098800eah.LIZ = NLETemplateModel.LJJZZI(nLETemplateModel.deepClone());
                    CancellableContinuation<Triple<? extends ArrayList<MediaItem>, ? extends ArrayList<TextItem>, ? extends NLETemplateModel>> cancellableContinuation = cancellableContinuationImpl;
                    Triple triple = new Triple(arrayListLIZ, arrayListLIZIZ, nLETemplateModel);
                    Result.m1866constructorimpl(triple);
                    cancellableContinuation.resumeWith(triple);
                    return;
                }
                CancellableContinuation<Triple<? extends ArrayList<MediaItem>, ? extends ArrayList<TextItem>, ? extends NLETemplateModel>> cancellableContinuation2 = cancellableContinuationImpl;
                Result.m1866constructorimpl(null);
                cancellableContinuation2.resumeWith(null);
            }

            @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
            public final void onProgress(float f, String str2) {
                if (this.LIZ.isFinishing()) {
                    return;
                }
                NLECutCompressActivity nLECutCompressActivity = this.LIZ;
                nLECutCompressActivity.X3((int) (f * nLECutCompressActivity.b * 100));
            }

            @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onError(int i, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("waitSourcePrepare[] onFailed : waitSource ");
                sb.append(str2);
                C1113830eyw.LIZIZ("cutui.CompressNLE", StringBuilderCache.release(sb));
                NLECutCompressActivity nLECutCompressActivity = this.LIZ;
                nLECutCompressActivity.f = i;
                nLECutCompressActivity.g = str2;
                if (cancellableContinuationImpl.isActive()) {
                    CancellableContinuation<Triple<? extends ArrayList<MediaItem>, ? extends ArrayList<TextItem>, ? extends NLETemplateModel>> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation.resumeWith(null);
                }
            }
        });
        nLETemplateSource.LJ();
        this.o = nLETemplateSource;
        Object result = cancellableContinuationImpl.getResult();
        if (result != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        DebugProbesKt.probeCoroutineSuspended(continuation);
        return result;
    }
}
