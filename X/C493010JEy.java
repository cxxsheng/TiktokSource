package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.minigame.merge.appbase.media.BdpChooseMediaCallback;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpChooseMediaParam;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493010JEy implements BdpChooseMediaCallback {
    public final /* synthetic */ BdpChooseMediaParam LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ C492720JDv LIZJ;

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseMediaCallback
    public final void onCancel() throws JSONException {
        BdpLogger.e("tmg_ReportWebViewJsBridge", "onCancel");
        this.LIZJ.LIZIZ(false, "chooseMedia:fail cancel", this.LIZIZ, 10502, null);
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseMediaCallback
    public final void onSuccess(List<BdpMediaEntity> list) throws JSONException {
        boolean z;
        if (list != null && !list.isEmpty()) {
            LinkedList linkedList = new LinkedList();
            Iterator<BdpMediaEntity> it = list.iterator();
            while (it.hasNext()) {
                linkedList.add(it.next().path);
            }
            boolean z2 = false;
            if (list.get(0).mediaFrom == 2) {
                z = true;
            } else {
                z = false;
            }
            JSONArray sizeType = this.LIZ.getSizeType();
            if (sizeType.length() == 1 && sizeType.opt(0).equals("original")) {
                z2 = true;
            }
            BdpPool.postLogic(new C0JF0(this, z, linkedList, z2));
            return;
        }
        onCancel();
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseMediaCallback
    public final void onFail(Integer num, String str) throws JSONException {
        BdpLogger.e("tmg_ReportWebViewJsBridge", "onFail", str);
        this.LIZJ.LIZIZ(false, "chooseMedia:internal error", this.LIZIZ, 10401, null);
    }

    public C493010JEy(C492720JDv c492720JDv, BdpChooseMediaParam bdpChooseMediaParam, int i) {
        this.LIZJ = c492720JDv;
        this.LIZ = bdpChooseMediaParam;
        this.LIZIZ = i;
    }
}
