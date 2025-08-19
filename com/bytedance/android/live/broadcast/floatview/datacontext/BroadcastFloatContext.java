package com.bytedance.android.live.broadcast.floatview.datacontext;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.broadcast.floatview.MessagePriority;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class BroadcastFloatContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final C951570alE b = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE f = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE g = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE h = C1606420rnR.LIZ(this, MessagePriority.NONE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE i;
    public final C951570alE j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FloatStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FloatStatus[] $VALUES;
        public static final FloatStatus DESTROY;
        public static final FloatStatus HIDDEN;
        public static final FloatStatus INIT;
        public static final FloatStatus NONE;
        public static final FloatStatus SHOWING;

        public static EnumEntries<FloatStatus> getEntries() {
            return $ENTRIES;
        }

        public static FloatStatus[] values() {
            return (FloatStatus[]) $VALUES.clone();
        }

        static {
            FloatStatus floatStatus = new FloatStatus("NONE", 0);
            NONE = floatStatus;
            FloatStatus floatStatus2 = new FloatStatus("INIT", 1);
            INIT = floatStatus2;
            FloatStatus floatStatus3 = new FloatStatus("HIDDEN", 2);
            HIDDEN = floatStatus3;
            FloatStatus floatStatus4 = new FloatStatus("SHOWING", 3);
            SHOWING = floatStatus4;
            FloatStatus floatStatus5 = new FloatStatus("DESTROY", 4);
            DESTROY = floatStatus5;
            FloatStatus[] floatStatusArr = {floatStatus, floatStatus2, floatStatus3, floatStatus4, floatStatus5};
            $VALUES = floatStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(floatStatusArr);
        }

        public static FloatStatus valueOf(String str) {
            return (FloatStatus) Enum.valueOf(FloatStatus.class, str);
        }

        public FloatStatus(String str, int i) {
        }
    }

    public final InterfaceC1162204Zt<Long> Zk1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, k[3]);
    }

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, k[5]);
    }

    public final InterfaceC1162204Zt<Integer> bl1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, k[4]);
    }

    public final InterfaceC1162204Zt<FloatStatus> cl1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, k[8]);
    }

    public final InterfaceC1162204Zt<Integer> dl1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, k[0]);
    }

    public final InterfaceC1162204Zt<HashMap<MessagePriority, Integer>> el1() {
        return (InterfaceC1162204Zt) this.i.LIZ(this, k[7]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BroadcastFloatContext.class, "showNumber", "getShowNumber()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BroadcastFloatContext.class, "startTime", "getStartTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BroadcastFloatContext.class, "showDuration", "getShowDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BroadcastFloatContext.class, "allShowDuration", "getAllShowDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(BroadcastFloatContext.class, "floatDragNumber", "getFloatDragNumber()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(BroadcastFloatContext.class, "clickFloat", "getClickFloat()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(BroadcastFloatContext.class, "currentShowingMessageType", "getCurrentShowingMessageType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(BroadcastFloatContext.class, "showedMessageNumber", "getShowedMessageNumber()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(BroadcastFloatContext.class, "floatStatus", "getFloatStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public BroadcastFloatContext() {
        HashMap map = new HashMap();
        for (MessagePriority messagePriority : MessagePriority.values()) {
            map.put(messagePriority, 0);
        }
        this.i = C1606420rnR.LIZ(this, map, AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, FloatStatus.NONE, AFLambdaS390S0000000_32.get$arr$(332));
        RxUtilKt.LJII(cl1().onValueChanged(), new ALambdaS914S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }
}
