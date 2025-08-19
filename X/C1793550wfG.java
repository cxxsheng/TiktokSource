package X;

import android.util.Size;
import com.byted.mgl.merge.service.api.host.BdpGameVideoEditor;
import com.byted.mgl.merge.service.api.host.BdpGameVideoEditorListener;
import com.byted.mgl.merge.service.api.host.BdpGameVideoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0wfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793550wfG {
    public final C1783070wOM LIZ = new C1783070wOM();

    /* JADX WARN: Multi-variable type inference failed */
    public final int LIZ(C1793540wfF c1793540wfF, final InterfaceC1793510wfC interfaceC1793510wfC) {
        char c;
        int size;
        C1783070wOM c1783070wOM = this.LIZ;
        if (c1783070wOM != null && (size = c1783070wOM.LIZIZ.size()) >= 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaEditor working busy, cur taskNum = ");
            sb.append(size);
            sb.append(", maxTaskNum = ");
            sb.append(3);
            interfaceC1793510wfC.onFail(-1002, StringBuilderCache.release(sb));
            return -1002;
        }
        final C1783070wOM c1783070wOM2 = this.LIZ;
        if (c1783070wOM2 != null) {
            final BdpGameVideoEditor videoEditor = ((BdpGameVideoService) BdpManager.getInst().getService(BdpGameVideoService.class)).getVideoEditor(HostAppInfoUtil.getHostApplication(), c1783070wOM2.LIZ);
            final int andIncrement = C1783080wON.LIZ.getAndIncrement();
            if (videoEditor == null) {
                interfaceC1793510wfC.onFail(-1000, "getVideoEditor fail");
            } else {
                int size2 = ((ArrayList) c1793540wfF.LIZJ).size();
                if (size2 == 0) {
                    interfaceC1793510wfC.onFail(-1001, "invalid params,videoPath can not be empty");
                    return -1001;
                }
                String[] strArr = new String[size2];
                int[] iArr = new int[size2];
                int[] iArr2 = new int[size2];
                float[] fArr = new float[size2];
                int i = size2 - 1;
                String[] strArr2 = new String[i];
                for (int i2 = 0; i2 < size2; i2++) {
                    C1793560wfH c1793560wfH = (C1793560wfH) ((ArrayList) c1793540wfF.LIZJ).get(i2);
                    String str = c1793560wfH.LIZ;
                    strArr[i2] = str;
                    iArr[i2] = c1793560wfH.LIZIZ;
                    iArr2[i2] = c1793560wfH.LIZJ;
                    fArr[i2] = c1793560wfH.LIZLLL;
                    if (iArr[i2] < 0) {
                        iArr[i2] = 0;
                    }
                    if (iArr2[i2] == -1) {
                        iArr2[i2] = C1783070wOM.LIZ(str);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("VideoElement: ");
                    sb2.append(c1793560wfH.toString());
                    AppBrandLogger.d("MediaEditImpl", StringBuilderCache.release(sb2));
                    if (i2 < i) {
                        if (i2 < ((ArrayList) c1793540wfF.LJFF).size()) {
                            strArr2[i2] = ((ArrayList) c1793540wfF.LJFF).get(i2);
                        } else {
                            strArr2[i2] = "";
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Transition: ");
                        sb3.append(strArr2[i2]);
                        AppBrandLogger.d("MediaEditImpl", StringBuilderCache.release(sb3));
                    }
                }
                int iInit = videoEditor.init(strArr, iArr, iArr2, strArr2, fArr);
                if (iInit != 0) {
                    interfaceC1793510wfC.onFail(iInit, "VideoEditor init fail,maybe params invalid,please check");
                    return -1001;
                }
                Iterator it = ((ArrayList) c1793540wfF.LIZLLL).iterator();
                while (it.hasNext()) {
                    C1793570wfI c1793570wfI = (C1793570wfI) it.next();
                    if (c1793570wfI.LIZIZ < 0) {
                        c1793570wfI.LIZIZ = 0;
                    }
                    if (c1793570wfI.LIZJ == -1) {
                        c1793570wfI.LIZJ = C1783070wOM.LIZ(c1793570wfI.LIZ);
                    }
                    if (c1793570wfI.LIZLLL < 0) {
                        c = 0;
                        c1793570wfI.LIZLLL = 0;
                    } else {
                        c = 0;
                    }
                    if (c1793570wfI.LJ == -1) {
                        c1793570wfI.LJ = C1783070wOM.LIZ(strArr[c]);
                    }
                    Object[] objArr = new Object[1];
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("AudioElement: ");
                    sb4.append(c1793570wfI);
                    objArr[c] = StringBuilderCache.release(sb4);
                    AppBrandLogger.d("MediaEditImpl", objArr);
                    videoEditor.addAudioTrack(c1793570wfI.LIZ, c1793570wfI.LIZIZ, c1793570wfI.LIZJ, c1793570wfI.LIZLLL, c1793570wfI.LJ);
                }
                videoEditor.prepare();
                Size size3 = c1793540wfF.LIZIZ;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final String str2 = c1793540wfF.LIZ;
                if (!videoEditor.compile(str2, size3, new BdpGameVideoEditorListener() { // from class: X.0wfJ
                    @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditorListener
                    public final void onCompileDone() {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        InterfaceC1793510wfC interfaceC1793510wfC2 = interfaceC1793510wfC;
                        if (interfaceC1793510wfC2 != null) {
                            interfaceC1793510wfC2.onSuccess(str2, jCurrentTimeMillis2);
                        }
                        videoEditor.destroy();
                        c1783070wOM2.LIZIZ.remove(andIncrement);
                    }

                    @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditorListener
                    public final void onProgress(float f) {
                        InterfaceC1793510wfC interfaceC1793510wfC2 = interfaceC1793510wfC;
                        if (interfaceC1793510wfC2 != null) {
                            interfaceC1793510wfC2.onProgress(f);
                        }
                    }

                    @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditorListener
                    public final void onCompileError(int i3, int i4, float f, String str3) {
                        InterfaceC1793510wfC interfaceC1793510wfC2 = interfaceC1793510wfC;
                        if (interfaceC1793510wfC2 != null) {
                            interfaceC1793510wfC2.onFail(i3, str3);
                        }
                        videoEditor.destroy();
                        c1783070wOM2.LIZIZ.remove(andIncrement);
                    }
                })) {
                    interfaceC1793510wfC.onFail(-1004, "VideoEditor compile return fail");
                    return -1004;
                }
                c1783070wOM2.LIZIZ.put(andIncrement, videoEditor);
                return andIncrement;
            }
        }
        return -1000;
    }
}
