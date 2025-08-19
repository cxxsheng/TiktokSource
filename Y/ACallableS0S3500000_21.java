package Y;

import X.C0ZHL;
import X.C897930Z4i;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public class ACallableS0S3500000_21 implements Callable {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$0(ACallableS0S3500000_21 aCallableS0S3500000_21) {
        String strLJI;
        String string;
        String strLJIIIIZZ;
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("button_type", (String) ((Ref.ObjectRef) aCallableS0S3500000_21.l4).element);
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aCallableS0S3500000_21.l3;
        C0ZHL c0zhl = (C0ZHL) aCallableS0S3500000_21.l5;
        String strLJ = null;
        if (c0zhl != null) {
            strLJI = C897930Z4i.LJI(c0zhl);
        } else {
            strLJI = null;
        }
        eventMapBuilder.appendParam("enter_from", strLJI);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("impr_id", aCallableS0S3500000_21.s0);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("is_aladdin", ProfileManager.VERSION);
        EventMapBuilder eventMapBuilder2 = (EventMapBuilder) aCallableS0S3500000_21.l3;
        JsonObject jsonObject = (JsonObject) aCallableS0S3500000_21.l6;
        if (jsonObject != null) {
            string = jsonObject.toString();
        } else {
            string = null;
        }
        eventMapBuilder2.appendParam("log_pb", string);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("rank", (Integer) aCallableS0S3500000_21.l7);
        EventMapBuilder eventMapBuilder3 = (EventMapBuilder) aCallableS0S3500000_21.l3;
        C0ZHL c0zhl2 = (C0ZHL) aCallableS0S3500000_21.l5;
        if (c0zhl2 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl2);
        } else {
            strLJIIIIZZ = null;
        }
        eventMapBuilder3.appendParam("search_id", strLJIIIIZZ);
        EventMapBuilder eventMapBuilder4 = (EventMapBuilder) aCallableS0S3500000_21.l3;
        C0ZHL c0zhl3 = (C0ZHL) aCallableS0S3500000_21.l5;
        if (c0zhl3 != null) {
            strLJ = C897930Z4i.LJ(c0zhl3);
        }
        eventMapBuilder4.appendParam("search_keyword", strLJ);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("search_result_id", aCallableS0S3500000_21.s1);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("token_type", aCallableS0S3500000_21.s2);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("btm", "a1128.b9768.c050293.d41201");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", ((EventMapBuilder) aCallableS0S3500000_21.l3).builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper$mobExpandButtonClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS0S3500000_21 aCallableS0S3500000_21) {
        String strLJI;
        String string;
        String strLJIIIIZZ;
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("button_type", (String) ((Ref.ObjectRef) aCallableS0S3500000_21.l4).element);
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aCallableS0S3500000_21.l3;
        C0ZHL c0zhl = (C0ZHL) aCallableS0S3500000_21.l5;
        String strLJ = null;
        if (c0zhl != null) {
            strLJI = C897930Z4i.LJI(c0zhl);
        } else {
            strLJI = null;
        }
        eventMapBuilder.appendParam("enter_from", strLJI);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("impr_id", aCallableS0S3500000_21.s0);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("is_aladdin", ProfileManager.VERSION);
        EventMapBuilder eventMapBuilder2 = (EventMapBuilder) aCallableS0S3500000_21.l3;
        JsonObject jsonObject = (JsonObject) aCallableS0S3500000_21.l6;
        if (jsonObject != null) {
            string = jsonObject.toString();
        } else {
            string = null;
        }
        eventMapBuilder2.appendParam("log_pb", string);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("rank", (Integer) aCallableS0S3500000_21.l7);
        EventMapBuilder eventMapBuilder3 = (EventMapBuilder) aCallableS0S3500000_21.l3;
        C0ZHL c0zhl2 = (C0ZHL) aCallableS0S3500000_21.l5;
        if (c0zhl2 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl2);
        } else {
            strLJIIIIZZ = null;
        }
        eventMapBuilder3.appendParam("search_id", strLJIIIIZZ);
        EventMapBuilder eventMapBuilder4 = (EventMapBuilder) aCallableS0S3500000_21.l3;
        C0ZHL c0zhl3 = (C0ZHL) aCallableS0S3500000_21.l5;
        if (c0zhl3 != null) {
            strLJ = C897930Z4i.LJ(c0zhl3);
        }
        eventMapBuilder4.appendParam("search_keyword", strLJ);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("search_result_id", aCallableS0S3500000_21.s1);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("token_type", aCallableS0S3500000_21.s2);
        ((EventMapBuilder) aCallableS0S3500000_21.l3).appendParam("btm", "a1128.b9768.c050293.d41201");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", ((EventMapBuilder) aCallableS0S3500000_21.l3).builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper$mobExpandButtonShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS0S3500000_21(EventMapBuilder eventMapBuilder, EventMapBuilder eventMapBuilder2, Ref.ObjectRef<String> objectRef, C0ZHL c0zhl, String str, JsonObject jsonObject, Integer num, String str2, String str3) {
        this.$t = str3;
        this.l3 = eventMapBuilder;
        this.l4 = eventMapBuilder2;
        this.l5 = objectRef;
        this.s0 = c0zhl;
        this.l6 = str;
        this.l7 = jsonObject;
        this.s1 = num;
        this.s2 = str2;
    }
}
