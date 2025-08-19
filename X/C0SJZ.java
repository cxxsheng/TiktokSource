package X;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJZ extends FrameLayout {
    public final AppCompatActivity a;
    public final int b;
    public final EffectCategoryResponse c;
    public final Function1<String, Unit> d;
    public final Function0<Pair<String, String>> e;
    public final C0S1H f;
    public final IAudioEffectParam g;
    public final C0SJ8 h;
    public RecyclerView i;
    public GridLayoutManager j;
    public C723400SJb k;
    public List<? extends Effect> l;

    /* renamed from: m, reason: collision with root package name */
    public String f2170m;
    public TextView n;

    public final String getCategoryName() {
        return this.f2170m;
    }

    @Override // android.view.View
    public final AppCompatActivity getContext() {
        return this.a;
    }

    public final EffectCategoryResponse getEffectCategoryInfo() {
        return this.c;
    }

    public final Function0<Pair<String, String>> getGetMobParams() {
        return this.e;
    }

    public final int getPosition() {
        return this.b;
    }

    public final Function1<String, Unit> getUpdateFavoriteOnSelected() {
        return this.d;
    }

    public final void LIZJ() {
        String effectPath;
        C723400SJb c723400SJb = this.k;
        if (c723400SJb != null) {
            if (c723400SJb.e.veAudioEffectParam == null) {
                c723400SJb.LLLLLILLIL();
                return;
            }
            c723400SJb.LLLLLILLIL();
            List<Effect> list = c723400SJb.a;
            int i = -1;
            if (list != null) {
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Effect effect = (Effect) obj;
                    if (effect.getUnzipPath() != null) {
                        String unzipPath = effect.getUnzipPath();
                        AudioEffectParam audioEffectParam = c723400SJb.e.veAudioEffectParam;
                        String uploadId = null;
                        if (audioEffectParam != null) {
                            effectPath = audioEffectParam.getEffectPath();
                        } else {
                            effectPath = null;
                        }
                        if (TextUtils.equals(unzipPath, effectPath)) {
                            String effectId = effect.getEffectId();
                            AudioEffectParam audioEffectParam2 = c723400SJb.e.veAudioEffectParam;
                            if (audioEffectParam2 != null) {
                                uploadId = audioEffectParam2.getUploadId();
                            }
                            if (TextUtils.equals(effectId, uploadId)) {
                                i = i2;
                            }
                        }
                    }
                    i2 = i3;
                }
            }
            c723400SJb.k = i;
            if (i < 0) {
                return;
            }
            c723400SJb.LLLLLJLJLL(i);
        }
    }

    public final int LIZ(Effect effect) {
        List<Effect> list;
        Intrinsics.checkNotNullParameter(effect, "effect");
        C723400SJb c723400SJb = this.k;
        if (c723400SJb != null && (list = c723400SJb.a) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (!Intrinsics.areEqual(((Effect) obj).getEffectId(), effect.getEffectId())) {
                    i = i2;
                } else {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aud1.vc.cat4.VcPageRecyclerViewContainer", "com_ss_android_ugc_aweme_shortvideo_edit_audioeffect_vc_categorypanel_VcPageRecyclerViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<? extends Effect> list) {
        List<Effect> mutableList;
        String effectPath;
        String uploadId;
        int i = 0;
        if (Intrinsics.areEqual(this.f2170m, "收藏")) {
            if (list != null && !list.isEmpty()) {
                TextView textView = this.n;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.n;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
        }
        this.l = list;
        C723400SJb c723400SJb = this.k;
        if (c723400SJb != null) {
            if (list != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            if (!Intrinsics.areEqual(mutableList, c723400SJb.a)) {
                ArrayList arrayList = new ArrayList();
                if (mutableList != null) {
                    for (Effect effect : mutableList) {
                        if (!C0SFF.LIZ(effect) || C0S06.LIZ(c723400SJb.e)) {
                            arrayList.add(effect);
                        }
                    }
                }
                c723400SJb.a = arrayList;
                c723400SJb.n = -1;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Effect effect2 = (Effect) next;
                    if (effect2.getUnzipPath() != null) {
                        String unzipPath = effect2.getUnzipPath();
                        AudioEffectParam audioEffectParam = c723400SJb.e.veAudioEffectParam;
                        if (audioEffectParam != null) {
                            effectPath = audioEffectParam.getEffectPath();
                        } else {
                            effectPath = null;
                        }
                        if (TextUtils.equals(unzipPath, effectPath)) {
                            String effectId = effect2.getEffectId();
                            AudioEffectParam audioEffectParam2 = c723400SJb.e.veAudioEffectParam;
                            if (audioEffectParam2 != null) {
                                uploadId = audioEffectParam2.getUploadId();
                            } else {
                                uploadId = null;
                            }
                            if (TextUtils.equals(effectId, uploadId)) {
                                c723400SJb.n = i;
                            }
                        }
                    }
                    i = i2;
                }
                c723400SJb.notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0SJZ(AppCompatActivity context, int i, EffectCategoryResponse effectCategoryResponse, boolean z, Function1<? super String, Unit> function1, Function0<Pair<String, String>> function0, C0S1H c0s1h, VideoPublishEditModel mModel, IAudioEffectParam iAudioEffectParam, C0SJ8 voiceEffectApi) {
        List<Effect> totalEffects;
        String name;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(voiceEffectApi, "voiceEffectApi");
        this.a = context;
        this.b = i;
        this.c = effectCategoryResponse;
        this.d = function1;
        this.e = function0;
        this.f = c0s1h;
        this.g = iAudioEffectParam;
        this.h = voiceEffectApi;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d20a3, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j1w);
        this.n = textView;
        if (textView != null) {
            textView.setText("你收藏的音色都会放在这里");
        }
        this.i = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zv__res_0x7f0aa899);
        this.j = new GridLayoutManager(context, 4);
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new C05WK());
        }
        RecyclerView recyclerView2 = this.i;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.j);
        }
        C723400SJb c723400SJb = new C723400SJb(context, c0s1h, mModel, iAudioEffectParam, voiceEffectApi, function1, function0);
        this.k = c723400SJb;
        RecyclerView recyclerView3 = this.i;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c723400SJb);
        }
        if (z) {
            this.f2170m = "收藏";
            List<? extends Effect> list = this.l;
            if (list != null && !list.isEmpty()) {
                TextView textView2 = this.n;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            } else {
                TextView textView3 = this.n;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
            C723400SJb c723400SJb2 = this.k;
            if (c723400SJb2 != null) {
                List<? extends Effect> list2 = this.l;
                C723400SJb.LLLLLJIL(c723400SJb2, list2 != null ? CollectionsKt___CollectionsKt.toMutableList((Collection) list2) : null);
                return;
            }
            return;
        }
        if (effectCategoryResponse != null) {
            totalEffects = effectCategoryResponse.getTotalEffects();
        } else {
            totalEffects = null;
        }
        this.l = totalEffects;
        this.f2170m = (effectCategoryResponse == null || (name = effectCategoryResponse.getName()) == null) ? "" : name;
        C723400SJb c723400SJb3 = this.k;
        if (c723400SJb3 == null) {
            return;
        }
        List<? extends Effect> list3 = this.l;
        C723400SJb.LLLLLJIL(c723400SJb3, list3 != null ? CollectionsKt___CollectionsKt.toMutableList((Collection) list3) : null);
    }
}
