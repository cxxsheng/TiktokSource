package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.bytedance.ies.popviewmanager.debug.PopViewRegistryInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12a7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19821212a7 {
    public static final PopViewRegistryInfo LIZ(InterfaceC19821612aB interfaceC19821612aB) {
        String strOwner;
        String strBusiness;
        String strDescription;
        Intrinsics.checkNotNullParameter(interfaceC19821612aB, "<this>");
        int priority = interfaceC19821612aB.getPriority();
        String id = interfaceC19821612aB.getId();
        String tag = interfaceC19821612aB.getTrigger().getTag();
        String string = interfaceC19821612aB.getCondition().toString();
        PopViewOwner popViewOwner = (PopViewOwner) interfaceC19821612aB.getClass().getAnnotation(PopViewOwner.class);
        String strDescription2 = null;
        if (popViewOwner != null) {
            strOwner = popViewOwner.owner();
        } else {
            strOwner = null;
        }
        PopViewBusiness popViewBusiness = (PopViewBusiness) interfaceC19821612aB.getClass().getAnnotation(PopViewBusiness.class);
        if (popViewBusiness != null) {
            strBusiness = popViewBusiness.business();
        } else {
            strBusiness = null;
        }
        PopViewDescription popViewDescription = (PopViewDescription) interfaceC19821612aB.getClass().getAnnotation(PopViewDescription.class);
        if (popViewDescription != null) {
            strDescription = popViewDescription.description();
        } else {
            strDescription = null;
        }
        TriggerDescription triggerDescription = (TriggerDescription) interfaceC19821612aB.getTrigger().getClass().getAnnotation(TriggerDescription.class);
        if (triggerDescription != null) {
            strDescription2 = triggerDescription.description();
        }
        return new PopViewRegistryInfo(priority, id, tag, string, strOwner, strBusiness, strDescription, strDescription2);
    }
}
