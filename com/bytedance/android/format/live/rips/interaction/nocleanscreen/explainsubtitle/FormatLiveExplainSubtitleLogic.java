package com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle;

import X.C1E1J;
import X.C2277271Dy6;
import X.C2277281Dy7;
import X.C2277931DzA;
import X.InterfaceC1162704Zy;
import X.InterfaceC2277241Dy3;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveExplainServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveExplainSubtitleLogic extends BasicRipsLogic<C1E1J> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277271Dy6 Companion;
    public FormatLiveExplainEvent curEvent;
    public int curIndex;
    public C2277281Dy7 explainServiceListener;
    public final ReadOnlyProperty explainServiceLogic$delegate;
    public final Lazy formatRoomContext$delegate;
    public long lastMsgEndTime;
    public long lastMsgStartTime;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;

    private final FormatLiveExplainServiceLogic getExplainServiceLogic() {
        return (FormatLiveExplainServiceLogic) this.explainServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        FormatLiveExplainServiceLogic explainServiceLogic = getExplainServiceLogic();
        if (explainServiceLogic != null) {
            explainServiceLogic.LJIILLIIL(this.explainServiceListener);
        }
    }

    private final long getMobEndDuration() {
        if (this.lastMsgStartTime <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - this.lastMsgStartTime;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        C2277281Dy7 c2277281Dy7;
        super.onDestroy();
        FormatLiveExplainServiceLogic explainServiceLogic = getExplainServiceLogic();
        if (explainServiceLogic != null && (c2277281Dy7 = this.explainServiceListener) != null) {
            explainServiceLogic.e.contains(c2277281Dy7);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Dy6] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveExplainSubtitleLogic.class, "explainServiceLogic", "getExplainServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveExplainServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveExplainSubtitleLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveExplainSubtitleLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.1Dy6
        };
    }

    public final void mobSubtitleEnd() {
        this.lastMsgEndTime = System.currentTimeMillis();
        FormatLiveExplainEvent formatLiveExplainEvent = this.curEvent;
        if (formatLiveExplainEvent != null) {
            HashMap map = new HashMap();
            map.put("trigger_type", FormatUtil.LJIIIIZZ(formatLiveExplainEvent));
            map.put("response_to_message_id", formatLiveExplainEvent.LJFF);
            map.put("message_id", formatLiveExplainEvent.LJ);
            map.put("avatar_explain_index", String.valueOf(this.curIndex));
            map.put("duration", String.valueOf(getMobEndDuration()));
            FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
            if (logServiceLogic != null) {
                logServiceLogic.LJIIZILJ("avatar_live_avatar_explain", map);
            }
        }
    }

    public final void mobSubtitleStart() {
        String str;
        FormatLiveExplainEvent formatLiveExplainEvent;
        this.lastMsgStartTime = System.currentTimeMillis();
        FormatLiveExplainEvent formatLiveExplainEvent2 = this.curEvent;
        if (formatLiveExplainEvent2 != null) {
            str = formatLiveExplainEvent2.LJFF;
        } else {
            str = null;
        }
        if (((str != null && str.length() != 0) || this.curIndex != 1) && (formatLiveExplainEvent = this.curEvent) != null) {
            HashMap map = new HashMap();
            map.put("trigger_type", FormatUtil.LJIIIIZZ(formatLiveExplainEvent));
            map.put("response_to_message_id", formatLiveExplainEvent.LJFF);
            map.put("message_id", formatLiveExplainEvent.LJ);
            map.put("avatar_explain_index", String.valueOf(this.curIndex));
            map.put("duration", String.valueOf(getMobFirstDuration(this.curIndex)));
            FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
            if (logServiceLogic != null) {
                logServiceLogic.LJIIZILJ("avatar_live_avatar_explain_first_token", map);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Dy7] */
    public FormatLiveExplainSubtitleLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.explainServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveExplainServiceLogic.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 49));
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.explainServiceListener = new InterfaceC2277241Dy3() { // from class: X.1Dy7
        };
    }

    private final long getMobFirstDuration(int i) {
        String str;
        C2277931DzA formatRoomContext;
        InterfaceC1162704Zy<Map<String, Long>> interfaceC1162704ZyEl1;
        Map<String, Long> value;
        Long l;
        if (i == 1) {
            FormatLiveExplainEvent formatLiveExplainEvent = this.curEvent;
            if (formatLiveExplainEvent == null || (str = formatLiveExplainEvent.LJFF) == null || (formatRoomContext = getFormatRoomContext()) == null || (interfaceC1162704ZyEl1 = formatRoomContext.El1()) == null || (value = interfaceC1162704ZyEl1.getValue()) == null || (l = value.get(str)) == null) {
                return 0L;
            }
            long jLongValue = l.longValue();
            if (jLongValue <= 0) {
                return 0L;
            }
            return System.currentTimeMillis() - jLongValue;
        }
        if (this.lastMsgEndTime <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - this.lastMsgEndTime;
    }
}
