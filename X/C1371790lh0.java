package X;

import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceSpace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371790lh0 {
    public static final Resource LIZ(Resource resource) {
        Intrinsics.checkNotNullParameter(resource, "<this>");
        Resource resource2 = new Resource();
        resource2.LJI(resource.LIZLLL());
        resource2.LJFF(resource.LIZJ());
        resource2.LJ(resource.LIZIZ());
        NLEImageSwigJNI.Resource_platform_set(resource2.LIZ, resource2, NLEImageSwigJNI.Resource_platform_get(resource.LIZ, resource));
        NLEImageSwigJNI.Resource_resource_space_set(resource2.LIZ, resource2, ResourceSpace.swigToEnum(NLEImageSwigJNI.Resource_resource_space_get(resource2.LIZ, resource2)).swigValue());
        return resource2;
    }
}
