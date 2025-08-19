package com.bytedance.android.live.lynx.ui.paidlive;

import com.bytedance.ies.xelement.live.LynxLiveLight$$PropsSetter;

/* loaded from: classes16.dex */
public class LynxLiveFeature$$PropsSetter extends LynxLiveLight$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r6.equals("roomdata") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r6.equals("extralogparams") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    @Override // com.bytedance.ies.xelement.live.LynxLiveLight$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r2 = r5
            com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature r2 = (com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature) r2
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -387704902: goto L12;
                case -172848379: goto L1b;
                case 3363353: goto L24;
                case 369508569: goto L2e;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "extralogparams"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L3c
            goto Le
        L1b:
            java.lang.String r0 = "roomdata"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L44
            goto Le
        L24:
            java.lang.String r0 = "mute"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 2
            goto L37
        L2e:
            java.lang.String r0 = "enablelynxenterroom"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 3
        L37:
            r1 = 0
            switch(r0) {
                case 0: goto L3c;
                case 1: goto L44;
                case 2: goto L4c;
                case 3: goto L5e;
                default: goto L3b;
            }
        L3b:
            goto Le
        L3c:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r2.setExtraLogParams(r0)
            return
        L44:
            java.lang.String r0 = r7.getString(r6)
            r2.setRoom(r0)
            return
        L4c:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L5a
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L5a:
            r2.setVolume(r1)
            return
        L5e:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L6c
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L6c:
            r2.setEnableEnterRoom(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
