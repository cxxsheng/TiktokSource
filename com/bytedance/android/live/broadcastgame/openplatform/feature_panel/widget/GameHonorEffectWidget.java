package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget;

import X.C17NF;
import X.C17RV;
import X.C17WD;
import X.C17WE;
import X.C17WG;
import Y.AOSubscribeS377S0200000_43;
import android.content.SharedPreferences;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.utils.Sp;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo;
import com.bytedance.android.livesdk.message.model.ILiveplaysHonorMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GameHonorEffectWidget extends C17WG implements OnMessageListener {
    public ViewGroup c;
    public C17NF d;
    public long f;
    public final CompositeDisposable a = new CompositeDisposable();
    public final LinkedList<C17WE> b = new LinkedList<>();
    public final Map<Long, C17RV> e = new LinkedHashMap();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3ff9;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final boolean isMergeMode() {
        return true;
    }

    @Override // X.C17WG, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        ALogger.i("GameHonorEffectWidget", "clear resource");
        this.b.clear();
        ((LinkedHashMap) this.e).clear();
        C17NF c17nf = this.d;
        if (c17nf != null) {
            this.a.remove(c17nf);
        }
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Set<String> hashSet;
        Integer num;
        float fFloatValue;
        Float f;
        Boolean bool;
        String str;
        ALogger.i("GameHonorEffectWidget", "unload widget");
        Object value = Sp.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        SharedPreferences sharedPreferences = (SharedPreferences) value;
        Long value2 = Long.valueOf(this.f);
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(value2, "value");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (value2.getClass() == String.class) {
            if (!(value2 instanceof String) || (str = (String) value2) == null) {
                str = "";
            }
            editorEdit.putString("ttlive_open_platform_honor_prev_message", str);
        } else {
            int iIntValue = 0;
            zBooleanValue = false;
            boolean zBooleanValue = false;
            iIntValue = 0;
            if (value2.getClass() == Boolean.class) {
                if ((value2 instanceof Boolean) && (bool = (Boolean) value2) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                editorEdit.putBoolean("ttlive_open_platform_honor_prev_message", zBooleanValue);
            } else if (value2.getClass() == Float.class) {
                if ((value2 instanceof Float) && (f = (Float) value2) != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                editorEdit.putFloat("ttlive_open_platform_honor_prev_message", fFloatValue);
            } else if (value2.getClass() == Long.class) {
                editorEdit.putLong("ttlive_open_platform_honor_prev_message", value2.longValue());
            } else if (value2.getClass() == Integer.class) {
                if ((value2 instanceof Integer) && (num = (Integer) value2) != null) {
                    iIntValue = num.intValue();
                }
                editorEdit.putInt("ttlive_open_platform_honor_prev_message", iIntValue);
            } else if (Set.class.isAssignableFrom(value2.getClass())) {
                if (!(value2 instanceof Set) || (hashSet = (Set) value2) == null) {
                    hashSet = new HashSet<>();
                }
                editorEdit.putStringSet("ttlive_open_platform_honor_prev_message", hashSet);
            }
        }
        editorEdit.apply();
        this.a.clear();
    }

    public final void Jg() {
        boolean z;
        if (!isAlive()) {
            return;
        }
        C17WE c17wePeek = this.b.peek();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle next message, next item ");
        sb.append(c17wePeek);
        ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb));
        if (c17wePeek == null) {
            if (this.e.isEmpty()) {
                Ig();
                return;
            }
            return;
        }
        if (!this.e.isEmpty()) {
            return;
        }
        this.b.poll();
        this.f = c17wePeek.LIZIZ;
        ILiveplaysHonorInfo iLiveplaysHonorInfo = c17wePeek.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (iLiveplaysHonorInfo.getDuration() + jCurrentTimeMillis <= iLiveplaysHonorInfo.getPlayEndTimestamp()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("play animation, can play ");
        sb2.append(z);
        ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb2));
        if (z) {
            ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(this, 84);
            C17NF c17nf = this.d;
            if (c17nf == null) {
                ViewGroup viewGroup = this.c;
                Intrinsics.checkNotNull(viewGroup);
                c17nf = new C17NF(this, viewGroup);
                this.d = c17nf;
                RxUtilKt.LIZIZ(c17nf, this.a);
            }
            C17WD c17wd = new C17WD(jCurrentTimeMillis, iLiveplaysHonorInfo, c17nf, aLambdaS927S0100000_43);
            RxUtilKt.LIZIZ(c17wd, this.a);
            this.e.put(Long.valueOf(c17wd.a), c17wd);
            C17NF c17nf2 = c17wd.c;
            c17nf2.getClass();
            Map data = MapsKt__MapsKt.mapOf(TuplesKt.to("honor_scene", Integer.valueOf(c17wd.b.getHonorScene())), TuplesKt.to("container_payload", c17wd.b.getBody()), TuplesKt.to("id", String.valueOf(c17wd.a)));
            Intrinsics.checkNotNullParameter(data, "data");
            Observable observableCreate = Observable.create(new AOSubscribeS377S0200000_43(c17nf2, data, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            RxUtilKt.LJII(observableCreate, new ALambdaS927S0100000_43(c17wd, 82));
            return;
        }
        Jg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.r4d);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive message, message id: ");
        if (iMessage != null) {
            lValueOf = Long.valueOf(iMessage.getMessageId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", water level: ");
        sb.append(this.f);
        ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb));
        if (iMessage != null && this.f != iMessage.getMessageId() && (iMessage instanceof ILiveplaysHonorMessage)) {
            Iterator<T> it = ((ILiveplaysHonorMessage) iMessage).getHonorInfos().iterator();
            while (it.hasNext()) {
                this.b.offer(new C17WE((ILiveplaysHonorInfo) it.next(), iMessage.getMessageId()));
            }
            Jg();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:299:0x045e  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r14) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 1797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget.GameHonorEffectWidget.onLoad(java.lang.Object[]):void");
    }
}
