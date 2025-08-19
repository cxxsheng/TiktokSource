package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.openplatform.api.model.shelf.AuditInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.AuditInfo")
/* loaded from: classes25.dex */
public final class AuditInfo implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<AuditInfo> CREATOR = new Parcelable.Creator<AuditInfo>() { // from class: X.0oGp
        @Override // android.os.Parcelable.Creator
        public final AuditInfo[] newArray(int i) {
            return new AuditInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AuditInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AuditInfo(parcel.readInt(), parcel.readInt(), parcel.readString());
        }
    };
    public static final C21247717yi e;

    @SerializedName("audit_type")
    public final int a;

    @SerializedName("audit_status")
    public final int b;

    @SerializedName("reject_reason")
    public final String c;
    public final transient ReflectiveFlexDataNode d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuditInfo)) {
            return false;
        }
        AuditInfo auditInfo = (AuditInfo) obj;
        return this.a == auditInfo.a && this.b == auditInfo.b && Intrinsics.areEqual(this.c, auditInfo.c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuditInfo(auditType=");
        sb.append(this.a);
        sb.append(", auditStatus=");
        sb.append(this.b);
        sb.append(", rejectReason=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeString(this.c);
    }

    public final int LIZIZ() {
        return this.a;
    }

    public final int getAuditStatus() {
        return this.b;
    }

    public final String getRejectReason() {
        return this.c;
    }

    public AuditInfo() {
        this(0, 0, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("audit_status", 2, c260330A2a, null), new C21247917yk("reject_reason", 3, C260390A2g.LIZJ, null), new C21247917yk("audit_type", 1, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AuditInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AuditInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(AuditInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public static AuditInfo LIZ(AuditInfo auditInfo) {
        return new AuditInfo(auditInfo.a, 0, auditInfo.c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuditInfo(ProtoReader reader) {
        this(0, 0, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public AuditInfo(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
