package X;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.service.plug.event.applog.timeline.BizPathModel;
import com.bytedance.bdp.service.plug.event.applog.timeline.TreeNode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02FM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FM {
    public final String LIZ;
    public final BizPathModel LIZIZ;
    public final HashMap<String, ArrayList<C02FJ>> LIZJ;
    public final HashMap<C02FJ, ArrayList<Integer>> LIZLLL;
    public final HashMap<Integer, HashSet<TreeNode>> LJ;
    public final int LJFF;

    public final void LIZIZ() {
        TreeNode treeNode;
        try {
            HashSet<TreeNode> hashSet = this.LJ.get(1);
            if (hashSet != null) {
                Iterator<TreeNode> it = hashSet.iterator();
                while (it.hasNext()) {
                    TreeNode next = it.next();
                    if (SystemClock.elapsedRealtime() - next.LIZLLL >= this.LIZIZ.getValidTimeDuration() && (treeNode = next.LJIIIZ) != null) {
                        treeNode.LIZIZ(next);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.ev.app1.ti.biz11", "cle1ifinval", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BizPathTimeline", e);
        }
    }

    public final void LIZ(TreeNode treeNode) {
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        int i = treeNode.LJIIIIZZ;
        if (!this.LJ.containsKey(Integer.valueOf(i))) {
            this.LJ.put(Integer.valueOf(i), new HashSet<>());
        }
        HashSet<TreeNode> hashSet = this.LJ.get(Integer.valueOf(i));
        if (hashSet != null) {
            hashSet.add(treeNode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo, com.bytedance.bdp.bdpbase.schema.SchemaInfo] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C02FJ r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02FM.LIZJ(X.02FJ):void");
    }

    public C02FM(String bizName, BizPathModel bizPathConfig) throws JSONException {
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        Intrinsics.checkNotNullParameter(bizPathConfig, "bizPathConfig");
        this.LIZ = bizName;
        this.LIZIZ = bizPathConfig;
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        int size = bizPathConfig.getStages().size();
        this.LJFF = size;
        for (int i = 0; i < size; i++) {
            String name = this.LIZIZ.getStages().get(i).getName();
            if (!this.LIZJ.containsKey(name)) {
                this.LIZJ.put(name, new ArrayList<>());
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject defaultMatchParams = this.LIZIZ.getDefaultMatchParams();
            if (defaultMatchParams != null) {
                Iterator<String> itKeys = defaultMatchParams.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "matchParams.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, defaultMatchParams.opt(next));
                }
            }
            JSONObject matchParams = this.LIZIZ.getStages().get(i).getMatchParams();
            if (matchParams != null) {
                Iterator<String> itKeys2 = matchParams.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "matchParams.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, matchParams.opt(next2));
                }
            }
            C02FJ c02fj = new C02FJ(name, jSONObject, 4);
            ArrayList<C02FJ> arrayList = this.LIZJ.get(name);
            if (arrayList != null && !arrayList.contains(c02fj)) {
                arrayList.add(c02fj);
            }
            if (!this.LIZLLL.containsKey(c02fj)) {
                this.LIZLLL.put(c02fj, new ArrayList<>());
            }
            ArrayList<Integer> arrayList2 = this.LIZLLL.get(c02fj);
            if (arrayList2 != null) {
                arrayList2.add(Integer.valueOf(i + 1));
            }
        }
        LIZ(new TreeNode(this, null, new C02FJ((String) null, (JSONObject) null, 7), true));
    }
}
