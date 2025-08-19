package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J16, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J16 implements IJoinCall<C0J4N, C0J4N> {
    public final /* synthetic */ C0J19 LIZ;

    public C0J16(C0J19 c0j19) {
        this.LIZ = c0j19;
    }

    @Override // com.bytedance.bdp.appbase.chain.IJoinCall
    public final Chain<C0J4N> call(C0J4N c0j4n, Flow flow) {
        Chain map;
        MetaInfo metaInfo;
        final C0J4N c0j4n2 = c0j4n;
        if (c0j4n2 != null) {
            BdpLogger.d("_MG_Data.guide", "fetchGuide: ", String.valueOf(c0j4n2));
            C0J4S c0j4sLIZIZ = c0j4n2.LIZIZ();
            C0J19 c0j19 = this.LIZ;
            c0j19.LIZIZ = c0j4sLIZIZ.LIZ;
            Chain<C0J4N> map2 = null;
            C0J18 c0j18 = null;
            c0j19.LJ = null;
            C0J4H setting = ((MGDataManager) this.LIZ.LIZ.getService(MGDataManager.class)).getSetting();
            final String str = c0j4sLIZIZ.LJI;
            if (!TextUtils.isEmpty(setting.LJII)) {
                str = setting.LJII;
            }
            if (!TextUtils.isEmpty(str)) {
                final C0J19 c0j192 = this.LIZ;
                if (TextUtils.equals(c0j192.LIZ.getAppInfo().getAppId(), str)) {
                    map = Chain.create().map((ICnCall<Object, N>) new ICnCall<Object, MetaInfo>() { // from class: X.0IuX
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public final MetaInfo call(Object obj, Flow flow2) throws Event {
                            throw new Event("target is self");
                        }
                    });
                } else {
                    MetaInfo metaInfo2 = c0j192.LJI;
                    if (metaInfo2 != null && TextUtils.equals(metaInfo2.appId, str)) {
                        map = Chain.simple(metaInfo2);
                    } else {
                        for (C0J18 c0j182 : ((MGDataManager) c0j192.LIZ.getService(MGDataManager.class)).getConfigAppIdModels()) {
                            if (TextUtils.equals(c0j182.LJFF, str)) {
                                c0j18 = c0j182;
                            }
                        }
                        if (c0j18 != null && (metaInfo = c0j18.LIZ) != null && TextUtils.equals(str, metaInfo.appId)) {
                            c0j192.LJI = c0j18.LIZ;
                            map = Chain.simple(c0j192.LJI);
                        } else {
                            Chain<Object> chainCreate = Chain.create();
                            BdpTask.Builder builder = new BdpTask.Builder();
                            builder.onIO();
                            builder.group(c0j192.LJFF);
                            chainCreate.postOnTask(builder);
                            map = chainCreate.join((IJoinCall<Object, N>) new IJoinCall<Object, MetaInfo>() { // from class: X.0IiM
                                @Override // com.bytedance.bdp.appbase.chain.IJoinCall
                                public final Chain<MetaInfo> call(Object obj, Flow flow2) {
                                    MetaInfo metaInfo3 = c0j192.LJI;
                                    if (metaInfo3 != null && TextUtils.equals(metaInfo3.appId, str)) {
                                        return Chain.simple(metaInfo3);
                                    }
                                    return C472530IYe.LIZJ(str);
                                }
                            }).map((ICnCall<N, N>) new ICnCall<MetaInfo, MetaInfo>() { // from class: X.0IiN
                                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                                public final MetaInfo call(MetaInfo metaInfo3, Flow flow2) throws Event {
                                    MetaInfo metaInfo4 = metaInfo3;
                                    if (metaInfo4 != null) {
                                        if (!TextUtils.isEmpty(metaInfo4.appId) && metaInfo4.isAppValid) {
                                            c0j192.LJI = metaInfo4;
                                            BdpLogger.d("_MG_Data.guide", "fetchTargetAppInfo: fetch Target Meta.succeed");
                                        } else {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(str);
                                            sb.append(" is not valid app");
                                            throw new Event(StringBuilderCache.release(sb));
                                        }
                                    }
                                    return metaInfo4;
                                }
                            });
                        }
                    }
                }
                map2 = map.map(new ICnCall() { // from class: X.0J17
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final Object call(Object obj, Flow flow2) {
                        C0J16 c0j16 = this.LIZ;
                        C0J4N c0j4n3 = c0j4n2;
                        MetaInfo metaInfo3 = (MetaInfo) obj;
                        c0j16.getClass();
                        if (metaInfo3 != null) {
                            C0J4S c0j4sLIZIZ2 = c0j4n3.LIZIZ();
                            c0j4sLIZIZ2.getClass();
                            c0j4sLIZIZ2.LJ = metaInfo3.icon;
                            if (TextUtils.isEmpty(c0j4sLIZIZ2.LIZLLL)) {
                                String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f1158d8);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(metaInfo3.appName);
                                sb.append(strLJIIJJI);
                                c0j4sLIZIZ2.LIZLLL = StringBuilderCache.release(sb);
                            }
                            c0j16.LIZ.LJ = metaInfo3;
                        }
                        return c0j4n3;
                    }
                });
            }
            this.LIZ.LIZJ = c0j4sLIZIZ;
            if (this.LIZ.LIZJ.LIZJ) {
                C0J19 c0j193 = this.LIZ;
                c0j193.LIZLLL = c0j193.LIZJ;
            }
            if (map2 == null) {
                return Chain.simple(c0j4n2);
            }
            return map2;
        }
        this.LIZ.LIZIZ = false;
        return Chain.simple(C0J4N.LIZLLL);
    }
}
