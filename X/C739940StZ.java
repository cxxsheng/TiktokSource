package X;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerViewModel;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectItemAdapter;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectViewModel;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricView;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0StZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739940StZ implements C1FMT {
    public final boolean a;
    public final Function0<EditLyricStickerViewModel> b;
    public final Scene c;
    public View d;
    public AppCompatActivity e;
    public StyleRecyclerView f;
    public LyricEffectItemAdapter g;
    public DmtStatusView h;
    public long i;
    public Disposable j;
    public List<EffectModel> k;
    public LyricEffectViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public String f2252m;
    public LifecycleOwner n;

    @Override // X.C1FMT
    public final void Qb(Effect rawEffect) {
        LyricEffectItemAdapter lyricEffectItemAdapter;
        Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
        this.i = System.currentTimeMillis();
        int iLIZ = LIZ(rawEffect);
        if (iLIZ >= 0 && (lyricEffectItemAdapter = this.g) != null) {
            lyricEffectItemAdapter.LLLLJI(iLIZ, 8);
        }
    }

    public final int LIZ(Effect rawEffect) {
        LyricEffectViewModel lyricEffectViewModel = this.l;
        if (lyricEffectViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
            lyricEffectViewModel = null;
        }
        lyricEffectViewModel.getClass();
        Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
        int iIndexOf = lyricEffectViewModel.h.indexOf(rawEffect);
        if (iIndexOf < 0) {
            int size = lyricEffectViewModel.h.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(rawEffect.getExtra(), lyricEffectViewModel.h.get(i).getExtra())) {
                    return i;
                }
            }
        }
        return iIndexOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.tools.view.style.StyleRecyclerView] */
    public final void LIZIZ(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            View view = this.d;
            Intrinsics.checkNotNull(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pw7).setVisibility(0);
            StyleRecyclerView styleRecyclerView = this.f;
            if (styleRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLyricEffectRecyclerView");
                styleRecyclerView = null;
            }
            styleRecyclerView.setVisibility(8);
            DmtStatusView dmtStatusView2 = this.h;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showLoading();
            return;
        }
        DmtStatusView dmtStatusView3 = this.h;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView3 = null;
        }
        dmtStatusView3.reset();
        View view2 = this.d;
        Intrinsics.checkNotNull(view2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pw7).setVisibility(8);
        ?? r0 = this.f;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("mLyricEffectRecyclerView");
        } else {
            dmtStatusView = r0;
        }
        dmtStatusView.setVisibility(0);
    }

    @Override // X.C1FMT
    public final void cm(Effect effect, ExceptionResult exceptionResult) {
        String strRelease;
        String effectId;
        String id;
        int iLIZ;
        Object stackTrace = "";
        if (effect != null && (iLIZ = LIZ(effect)) >= 0) {
            LyricEffectItemAdapter lyricEffectItemAdapter = this.g;
            Intrinsics.checkNotNull(lyricEffectItemAdapter);
            lyricEffectItemAdapter.LLLLJI(iLIZ, 32);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            Integer numValueOf = null;
            if (exceptionResult == null || (strRelease = exceptionResult.getMsg()) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                if (exceptionResult != null && exceptionResult.getErrorCode() == -1) {
                    Exception exception = exceptionResult.getException();
                    stackTrace = exception != null ? exception.getStackTrace() : null;
                }
                sb.append(stackTrace);
                strRelease = StringBuilderCache.release(sb);
            }
            jSONObject.put("duration", System.currentTimeMillis() - this.i);
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            jSONObject.put("effect_id", effectId);
            if (effect != null) {
                id = effect.getId();
            } else {
                id = null;
            }
            jSONObject.put("id", id);
            if (exceptionResult != null) {
                numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
            }
            jSONObject.put("errorCode", String.valueOf(numValueOf));
            jSONObject.put("errorMsg", strRelease);
            TerminalMonitor.monitorStatusRate("aweme_type_download_font_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.lyr.lyr3", "odowfai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C739940StZ(boolean z, Function0 editLyricStickerViewModel, LyricView scene) {
        Intrinsics.checkNotNullParameter(editLyricStickerViewModel, "editLyricStickerViewModel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = z;
        this.b = editLyricStickerViewModel;
        this.c = scene;
        this.k = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    @Override // X.C1FMT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cH(com.ss.android.ugc.effectmanager.effect.model.Effect r15, com.ss.android.ugc.effectmanager.effect.model.Effect r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C739940StZ.cH(com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.effectmanager.effect.model.Effect, boolean):void");
    }
}
