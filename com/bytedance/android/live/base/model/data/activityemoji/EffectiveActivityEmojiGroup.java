package com.bytedance.android.live.base.model.data.activityemoji;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2590009yh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class EffectiveActivityEmojiGroup implements InterfaceC2508409lX {
    public static final C2590009yh Companion = new C2590009yh();
    public static final InterfaceC21248117ym<EffectiveActivityEmojiGroup> META;
    public static final InterfaceC21252217zR meta_emoji_group;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_start_time;

    @SerializedName("emoji_group")
    public ActivityEmojiGroup _emojiGroup;

    @SerializedName("end_time")
    public long _endTime;

    @SerializedName("start_time")
    public long _startTime;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectiveActivityEmojiGroup(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ActivityEmojiGroup getEmojiGroup() {
        return this._emojiGroup;
    }

    public final long getEndTime() {
        return this._endTime;
    }

    public final long getStartTime() {
        return this._startTime;
    }

    public final ActivityEmojiGroup get_emojiGroup() {
        return this._emojiGroup;
    }

    public final long get_endTime() {
        return this._endTime;
    }

    public final long get_startTime() {
        return this._startTime;
    }

    public final void setEmojiGroup(ActivityEmojiGroup activityEmojiGroup) {
        this._emojiGroup = activityEmojiGroup;
    }

    public final void setEndTime(long j) {
        this._endTime = j;
    }

    public final void setStartTime(long j) {
        this._startTime = j;
    }

    public final void set_emojiGroup(ActivityEmojiGroup activityEmojiGroup) {
        this._emojiGroup = activityEmojiGroup;
    }

    public final void set_endTime(long j) {
        this._endTime = j;
    }

    public final void set_startTime(long j) {
        this._startTime = j;
    }

    public EffectiveActivityEmojiGroup() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("emoji_group", 1, new C21247617yh("webcast.data.ActivityEmojiGroup"), AFLambdaS301S0000000_5.get$arr$(187));
        meta_emoji_group = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start_time", 2, c0a2z, null);
        meta_start_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("end_time", 3, c0a2z, null);
        meta_end_time = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EffectiveActivityEmojiGroup.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.EffectiveActivityEmojiGroup");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(EffectiveActivityEmojiGroup.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
