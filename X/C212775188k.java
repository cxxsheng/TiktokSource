package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceTimeSettingDialog;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.188k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212775188k extends AbstractC212786188v {

    /* renamed from: m, reason: collision with root package name */
    public static final C212776188l f4454m;
    public static final /* synthetic */ KProperty<Object>[] n;
    public static final String o;
    public final C951570alE k;
    public final C951570alE l;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.188l] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C212775188k.class, "saveStarLiveTime", "getSaveStarLiveTime()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C212775188k.class, "cancelStartLiveTime", "getCancelStartLiveTime()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        f4454m = new Object() { // from class: X.188l
        };
        o = "TTLIVE_AnnounceTimeSettingViewModel";
    }

    @Override // X.AbstractC212786188v
    public final void el1(C289320BFn action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C289370BFs) {
            AnnouncementDataSource announcementDataSource = this.h;
            if (announcementDataSource != null) {
                C09B5<AnnouncementInfo> c09b5 = announcementDataSource.b;
                AnnouncementInfo value = c09b5.getValue();
                if (value != null) {
                    C182W c182w = value.dateInfo;
                    if (c182w != null) {
                        c182w.LIZ = ((C289370BFs) action).LIZ;
                    }
                } else {
                    value = null;
                }
                c09b5.setValue(value);
                AnnouncementInfo value2 = announcementDataSource.b.getValue();
                if (value2 != null) {
                    value2.editTime = !Intrinsics.areEqual((Object) null, ((C289370BFs) action).LIZ);
                }
            }
            ((InterfaceC1616790s4A) this.k.LIZ(this, n[0])).LIZ(Boolean.TRUE);
        }
        if (action instanceof C289350BFq) {
            ((InterfaceC1616790s4A) this.l.LIZ(this, n[1])).LIZ(Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C212775188k(Context context, AnnounceTimeSettingDialog lifeOwner) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.k = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.l = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    }
}
