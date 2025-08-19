package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;

/* loaded from: classes43.dex */
public class Seek extends AVTransportAction {
    public static final String TAG = "Seek";
    public boolean mIsAfterPlay;
    public String target;

    @Override // com.byted.dlna.source.action.BaseAction
    public Boolean execute(Service service) {
        if (service == null) {
            return Boolean.FALSE;
        }
        Action action = service.getAction("Seek");
        if (action == null) {
            return Boolean.FALSE;
        }
        if (this.mIsAfterPlay) {
            return Boolean.valueOf(checkStateAndSeek(action));
        }
        action.setArgumentValue("InstanceID", "0");
        action.setArgumentValue("Unit", "REL_TIME");
        action.setArgumentValue("Target", this.target);
        return Boolean.valueOf(action.postControlAction());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:5|(1:7)(7:15|(1:17)|18|25|19|22|(0)(0))|8|(2:27|12)|18|25|19|22|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003f A[EDGE_INSN: B:28:0x003f->B:13:0x003f BREAK  A[LOOP:0: B:3:0x0001->B:29:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:3:0x0001->B:29:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean checkStateAndSeek(com.byted.cast.linkcommon.cybergarage.upnp.Action r7) throws java.lang.InterruptedException {
        /*
            r6 = this;
            r3 = 0
        L1:
            com.byted.dlna.source.action.GetPositionInfo r1 = new com.byted.dlna.source.action.GetPositionInfo
            com.byted.cast.linkcommon.cybergarage.upnp.Device r0 = r6.device
            r1.<init>(r0)
            java.lang.Object r4 = r1.execute()
            com.byted.dlna.source.bean.PositionInfo r4 = (com.byted.dlna.source.bean.PositionInfo) r4
            if (r4 == 0) goto L72
            java.lang.String r0 = r4.absTime
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 != 0) goto L59
            java.lang.String r0 = r4.absTime
            long r4 = com.byted.cast.common.Utils.changeToTimestamp(r0)
        L20:
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L68
            r1 = 3000(0xbb8, double:1.482E-320)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L68
            java.lang.String r2 = com.byted.dlna.source.action.Seek.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " video is play，retryCount is"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.byted.cast.common.Logger.d(r2, r0)
        L3f:
            java.lang.String r1 = "InstanceID"
            java.lang.String r0 = "0"
            r7.setArgumentValue(r1, r0)
            java.lang.String r1 = "Unit"
            java.lang.String r0 = "REL_TIME"
            r7.setArgumentValue(r1, r0)
            java.lang.String r1 = "Target"
            java.lang.String r0 = r6.target
            r7.setArgumentValue(r1, r0)
            boolean r0 = r7.postControlAction()
            return r0
        L59:
            java.lang.String r0 = r4.relTime
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L68
            java.lang.String r0 = r4.relTime
            long r4 = com.byted.cast.common.Utils.changeToTimestamp(r0)
            goto L20
        L68:
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L6e
            goto L72
        L6e:
            r0 = move-exception
            r0.printStackTrace()
        L72:
            int r3 = r3 + 1
            r0 = 3
            if (r3 < r0) goto L1
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.dlna.source.action.Seek.checkStateAndSeek(com.byted.cast.linkcommon.cybergarage.upnp.Action):boolean");
    }

    public Seek(Device device, String str, boolean z) {
        super(device);
        this.target = str;
        this.mIsAfterPlay = z;
    }
}
