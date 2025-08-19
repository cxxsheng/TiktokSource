package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceRepeatWeekChooseDialog;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.188f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212770188f extends AbstractC212786188v {

    /* renamed from: m, reason: collision with root package name */
    public static final C212771188g f4453m;
    public static final /* synthetic */ KProperty<Object>[] n;
    public static final String o;
    public final C951570alE k;
    public final C951570alE l;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.188g] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C212770188f.class, "closeDialogEvent", "getCloseDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C212770188f.class, "submitBtnEnable", "getSubmitBtnEnable()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        f4453m = new Object() { // from class: X.188g
        };
        o = "AnnounceRepeatWeekViewModel";
    }

    @Override // X.AbstractC212786188v
    public final void el1(C289320BFn action) {
        C09B5<AnnouncementInfo> c09b5;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C289380BFt) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : ((C289380BFt) action).LIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((Boolean) obj).booleanValue()) {
                    if (i != 6) {
                        arrayList.add(Integer.valueOf(i2));
                    } else {
                        arrayList.add(0);
                    }
                }
                i = i2;
            }
            ArrayList<C182Z> arrayList2 = new ArrayList<>();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = AnnouncementTimeHelper.LIZ.getNameMap().get(Integer.valueOf(((Number) it.next()).intValue()));
                if (str != null && str.length() != 0) {
                    arrayList2.add(new C182Z(str, true));
                }
            }
            AnnouncementDataSource announcementDataSource = this.h;
            if (announcementDataSource != null && (c09b5 = announcementDataSource.b) != null) {
                AnnouncementInfo value = c09b5.getValue();
                if (value != null) {
                    C182W c182w = value.dateInfo;
                    if (c182w != null) {
                        c182w.LIZIZ = arrayList2;
                    }
                } else {
                    value = null;
                }
                c09b5.setValue(value);
            }
            ((InterfaceC1616790s4A) this.k.LIZ(this, n[0])).LIZ(Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C212770188f(Context context, AnnounceRepeatWeekChooseDialog lifeOwner) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.k = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.l = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
