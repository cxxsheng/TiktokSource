package com.bytedance.android.live.lynx.ui;

import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes16.dex */
public class ECLynxLiveView$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r6.equals("objectfit") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r6.equals("qualities") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r6.equals("streamData") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r6.equals("poster") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r6.equals("volume") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r6.equals("room-id") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r6.equals("liveData") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r1 = r5
            com.bytedance.android.live.lynx.ui.ECLynxLiveView r1 = (com.bytedance.android.live.lynx.ui.ECLynxLiveView) r1
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -1785664369: goto L12;
                case -1489589134: goto L1c;
                case -1247523363: goto L25;
                case -1195248822: goto L2e;
                case -982450867: goto L37;
                case -810883302: goto L40;
                case 3363353: goto L49;
                case 1379844941: goto L57;
                case 1417199286: goto L60;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "share-player"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 0
            goto L52
        L1c:
            java.lang.String r0 = "objectfit"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L7b
            goto Le
        L25:
            java.lang.String r0 = "qualities"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L83
            goto Le
        L2e:
            java.lang.String r0 = "streamData"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L8b
            goto Le
        L37:
            java.lang.String r0 = "poster"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L93
            goto Le
        L40:
            java.lang.String r0 = "volume"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L9b
            goto Le
        L49:
            java.lang.String r0 = "mute"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 6
        L52:
            r2 = 0
            switch(r0) {
                case 0: goto L69;
                case 1: goto L7b;
                case 2: goto L83;
                case 3: goto L8b;
                case 4: goto L93;
                case 5: goto L9b;
                case 6: goto La4;
                case 7: goto Lb6;
                case 8: goto Lbe;
                default: goto L56;
            }
        L56:
            goto Le
        L57:
            java.lang.String r0 = "room-id"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lb6
            goto Le
        L60:
            java.lang.String r0 = "liveData"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lbe
            goto Le
        L69:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L77
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L77:
            r1.setSharePlayer(r2)
            return
        L7b:
            java.lang.String r0 = r7.getString(r6)
            r1.setObjectfit(r0)
            return
        L83:
            java.lang.String r0 = r7.getString(r6)
            r1.setQualities(r0)
            return
        L8b:
            java.lang.String r0 = r7.getString(r6)
            r1.setStreamData(r0)
            return
        L93:
            java.lang.String r0 = r7.getString(r6)
            r1.setPoster(r0)
            return
        L9b:
            r0 = 0
            float r0 = r7.getFloat(r6, r0)
            r1.setVolume(r0)
            return
        La4:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto Lb2
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        Lb2:
            r1.setMute(r2)
            return
        Lb6:
            java.lang.String r0 = r7.getString(r6)
            r1.setRoomId(r0)
            return
        Lbe:
            java.lang.String r0 = r7.getString(r6)
            r1.setLiveData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.ECLynxLiveView$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
