package X;

import android.os.Bundle;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;

/* renamed from: X.0ieF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254760ieF {
    public static final SceneInfoNode LIZIZ(Bundle bundle) {
        String string = bundle.getString("name");
        SceneInfoNode sceneInfoNodeLIZIZ = null;
        if (string == null) {
            return null;
        }
        String string2 = bundle.getString("action");
        String string3 = bundle.getString("type");
        if (string3 == null) {
            string3 = SceneInfoType.unknown.name();
        }
        SceneInfoType sceneInfoTypeValueOf = SceneInfoType.valueOf(string3);
        boolean z = bundle.getBoolean("needTransform");
        Bundle bundle2 = bundle.getBundle("producer");
        if (bundle2 != null) {
            sceneInfoNodeLIZIZ = LIZIZ(bundle2);
        }
        SceneInfoNode sceneInfoNode = new SceneInfoNode(string, string2, sceneInfoTypeValueOf, sceneInfoNodeLIZIZ);
        sceneInfoNode.setNeedTransform(z);
        return sceneInfoNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.os.Bundle LIZ(com.bytedance.timon.scenecontext.api.SceneInfoNode r4, boolean r5) {
        /*
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r1 = r4.getName()
            java.lang.String r0 = "name"
            r3.putString(r0, r1)
            java.lang.String r1 = "action"
            java.lang.String r0 = r4.getAction()
            r3.putString(r1, r0)
            com.bytedance.timon.scenecontext.api.SceneInfoType r0 = r4.getType()
            java.lang.String r1 = r0.name()
            java.lang.String r0 = "type"
            r3.putString(r0, r1)
            java.lang.String r1 = "needTransform"
            boolean r0 = r4.getNeedTransform()
            r3.putBoolean(r1, r0)
            if (r5 == 0) goto L5d
            com.bytedance.timon.scenecontext.api.SceneInfoNode r0 = r4.getProducer()
            if (r0 == 0) goto L5d
            com.bytedance.timon.scenecontext.api.SceneInfoNode r2 = r4.getProducer()
            r1 = 0
            if (r2 == 0) goto L58
            X.0ieM r0 = com.bytedance.timon.scenecontext.api.SceneInfoNode.Companion
            r0.getClass()
            boolean r0 = com.bytedance.timon.scenecontext.api.SceneInfoNode.isEnableInvokePath
            if (r0 == 0) goto L5e
            com.bytedance.timon.scenecontext.api.SceneInfoNode r0 = r4.getProducer()
            if (r0 == 0) goto L4f
            com.bytedance.timon.scenecontext.api.SceneInfoType r1 = r0.getType()
        L4f:
            com.bytedance.timon.scenecontext.api.SceneInfoType r0 = com.bytedance.timon.scenecontext.api.SceneInfoType.activity
            if (r1 == r0) goto L5e
            r0 = 1
        L54:
            android.os.Bundle r1 = LIZ(r2, r0)
        L58:
            java.lang.String r0 = "producer"
            r3.putBundle(r0, r1)
        L5d:
            return r3
        L5e:
            r0 = 0
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1254760ieF.LIZ(com.bytedance.timon.scenecontext.api.SceneInfoNode, boolean):android.os.Bundle");
    }
}
