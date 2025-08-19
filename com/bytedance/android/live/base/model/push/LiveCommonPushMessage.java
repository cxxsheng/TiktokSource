package com.bytedance.android.live.base.model.push;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.CommonPushMessage")
/* loaded from: classes27.dex */
public final class LiveCommonPushMessage extends BaseLiveMessage implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f5564m;
    public LocalIcon a;
    public Countdown b;
    public boolean c;
    public CharSequence d;
    public final transient ReflectiveFlexDataNode e;

    @SerializedName("icon")
    public ImageModel f;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String g;

    @SerializedName("text")
    public String h;

    @SerializedName("button")
    public String i;

    @SerializedName("schema")
    public String j;

    @SerializedName("duration")
    public long k;

    @SerializedName(Scene.SCENE_SERVICE)
    public String l;

    public final String getContent() {
        return this.h;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final void setButtonText(String str) {
        this.i = str;
    }

    public final void setContent(String str) {
        this.h = str;
    }

    public final void setDuration(long j) {
        this.k = j;
    }

    public final void setScene(String str) {
        this.l = str;
    }

    public final void setTitle(String str) {
        this.g = str;
    }

    public LiveCommonPushMessage() {
        this.type = MessageType.COMMON_PUSH_MESSAGE;
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(19));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("text", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("button", 5, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("schema", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("duration", 7, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk7 = new C21247917yk(Scene.SCENE_SERVICE, 8, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk6, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(2)), c21247917yk, c21247917yk3, c21247917yk2, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveCommonPushMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommonPushMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        f5564m = new C21247717yi(LiveCommonPushMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setCountdown(Countdown countdown) {
        this.b = countdown;
    }

    public final void setLocalIcon(LocalIcon localIcon) {
        this.a = localIcon;
    }

    public final void setShowRightArrow(boolean z) {
        this.c = z;
    }

    public final void setSpannableDesc(CharSequence charSequence) {
        this.d = charSequence;
    }

    public static final class Countdown {
        public final long LIZ;

        public final Object[] LIZ() {
            return new Object[]{Long.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Countdown) {
                return CheckNpe.checkEqual(((Countdown) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LiveCommonPushMessage$Countdown:%s", LIZ());
        }

        public Countdown(long j) {
            this.LIZ = j;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveCommonPushMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.COMMON_PUSH_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f5564m);
    }

    public static final class LocalIcon {
        public final int LIZ;
        public final int LIZIZ;
        public final Drawable LIZJ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LocalIcon) {
                return CheckNpe.checkEqual(((LocalIcon) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LiveCommonPushMessage$LocalIcon:%s,%s,%s", LIZ());
        }

        public LocalIcon(int i, int i2, Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            this.LIZ = i;
            this.LIZIZ = i2;
            this.LIZJ = drawable;
        }
    }
}
