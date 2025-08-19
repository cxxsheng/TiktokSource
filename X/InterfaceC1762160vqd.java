package X;

import com.bef.effectsdk.message.MessageCenter;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.vesdk.VEARCoreParam;
import com.ss.android.vesdk.VEEffectFilterTime;
import com.ss.android.vesdk.VEPreloadContext;
import com.ss.android.vesdk.VEPreloadNodeParam;
import com.ss.android.vesdk.VEPreloadNodesResult;
import com.ss.android.vesdk.entities.VEEffectBGMStatus;
import com.ss.android.vesdk.entities.VESensorEvent;
import com.ss.android.vesdk.entities.VESlamAction;
import com.ss.android.vesdk.entities.VETouchEvent;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.listener.VEOnARTextCallback;
import java.util.List;

/* renamed from: X.0vqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1762160vqd {
    void LIZJ(int i, long j, long j2, String str);

    String LIZLLL(String str);

    void LJFF(C1762420vr3 c1762420vr3);

    int LJII(String str, String str2);

    int LJIIJJI(VETouchEvent vETouchEvent);

    void LJIILIIL();

    int LJIILJJIL(VESensorEvent vESensorEvent);

    C697890RIy LJIILLIIL();

    int LJIIZILJ(String[] strArr, VEFrame[] vEFrameArr, boolean z);

    int LJIJJ(C1762490vrA c1762490vrA);

    int LJIJJLI(VEEffectFilterParam vEEffectFilterParam);

    String LJJIII(int i);

    int LJJIIZI();

    void LJJIJL(VEOnARTextCallback vEOnARTextCallback);

    int LJJIJLIJ(boolean z);

    int LJJJ(boolean z);

    void LJJJJI(MessageCenter.Listener listener);

    int[] LJJJJL(String str, String str2);

    int LJJJJZ(C1762950vru c1762950vru);

    int[][] LJJL(String[] strArr, String[] strArr2);

    int LJJLIIIJJIZ(VESlamAction vESlamAction);

    int LJJLJ(VEEffectBGMStatus vEEffectBGMStatus);

    int LLIL(float f);

    int cancelPreloadNodes(List<VEPreloadNodeParam> list);

    int exportResource(String str);

    VEEffectFilterTime getEffectFilterTime(long j);

    long getEffectHandler();

    float getFilterIntensity(String str);

    C702790Rak getFrameCostStatistics();

    VEPreloadNodesResult getPreloadNodesResult();

    void resetFrameCostStatistics();

    void setARCoreParam(VEARCoreParam vEARCoreParam);

    int setRenderCacheString(String str, String str2);

    int updatePreloadNodes(List<VEPreloadNodeParam> list, VEPreloadContext vEPreloadContext);
}
