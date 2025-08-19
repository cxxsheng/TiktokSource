package X;

import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGL, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGL extends ResourceHandler {
    public final ResourceHandler LIZ;
    public final Map<String, String> LIZIZ;

    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    public final void delete() {
        this.LIZ.delete();
    }

    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    public final void finalize() {
        this.LIZ.delete();
    }

    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    public final void swigReleaseOwnership() {
        this.LIZ.swigReleaseOwnership();
    }

    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    public final void swigTakeOwnership() {
        this.LIZ.swigTakeOwnership();
    }

    public C1IGL(ResourceHandler handler) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
        this.LIZIZ = linkedHashMap;
    }

    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    public final String GetResource(Resource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        String str = this.LIZIZ.get(resource.LIZIZ());
        if (str == null) {
            String strGetResource = this.LIZ.GetResource(resource);
            Intrinsics.checkNotNullExpressionValue(strGetResource, "GetResource(...)");
            return strGetResource;
        }
        return str;
    }

    public final void LIZ(String resourceId, String str) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        if (str != null && str.length() > 0) {
            this.LIZIZ.put(resourceId, str);
        } else {
            this.LIZIZ.remove(resourceId);
        }
    }
}
