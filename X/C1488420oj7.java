package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceShowSettingDialog;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0oj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1488420oj7 extends AbstractC212786188v {
    public static final C192303105a o;
    public static final /* synthetic */ KProperty<Object>[] p;
    public static final String q;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f3397m;
    public final List<Long> n;

    public final InterfaceC1162204Zt<C0USR> jl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, p[0]);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.105a] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1488420oj7.class, "uiState", "getUiState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1488420oj7.class, "groupChooseCount", "getGroupChooseCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1488420oj7.class, "dialogClose", "getDialogClose()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        o = new Object() { // from class: X.105a
        };
        q = "TTLIVE_AnnounceShowSettingViewModel";
    }

    @Override // X.AbstractC212786188v
    public final void el1(C289320BFn action) {
        C09B5<AnnouncementInfo> c09b5;
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C289330BFo) {
            AnnouncementDataSource announcementDataSource = this.h;
            if (announcementDataSource != null && (c09b5 = announcementDataSource.b) != null) {
                AnnouncementInfo value = c09b5.getValue();
                Integer num = null;
                if (value != null) {
                    if (((C289330BFo) action).LIZ) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    value.autoPublishSwitch = i;
                    AnnouncementInfo announcementInfo = this.h.c;
                    if (announcementInfo != null) {
                        num = announcementInfo.autoPublishSwitch;
                    }
                    value.editAutoPublishSwitch = !Intrinsics.areEqual(i, num);
                } else {
                    value = null;
                }
                c09b5.setValue(value);
            }
            C289330BFo c289330BFo = (C289330BFo) action;
            if (c289330BFo.LIZ) {
                InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = Zk1();
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e2c);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                interfaceC1616790s4AZk1.LIZ(strLJJIII);
            }
            InterfaceC1162204Zt<C0USR> interfaceC1162204ZtJl1 = jl1();
            C0USR value2 = jl1().getValue();
            boolean z = c289330BFo.LIZ;
            value2.getClass();
            interfaceC1162204ZtJl1.setValue(new C0USR(z));
        }
        if (action instanceof C289290BFk) {
            ((InterfaceC1616790s4A) this.f3397m.LIZ(this, p[2])).LIZ(Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1488420oj7(Context context, AnnounceShowSettingDialog lifeOwner) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.k = C1606420rnR.LIZ(this, new C0USR(false), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.f3397m = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.n = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{10L, 20L, 30L, 40L, 60L, 90L, 120L});
    }
}
