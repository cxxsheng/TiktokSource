package X;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.13GD, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13GD {
    boolean cancelAllRankTaskWithScene(String str);

    <ORIGIN_MODEL> C13F2<BaseRankModel<ORIGIN_MODEL>> getCandidateManagerByScene(String str);

    <ORIGIN_MODEL> void registerScene(String str, C20022813Fv<ORIGIN_MODEL> c20022813Fv);

    <ORIGIN_MODEL> void reportRankResult(C20022813Fv<ORIGIN_MODEL> c20022813Fv, Map<String, String> map);

    <ORIGIN_MODEL> void startAsyncTask(C13GA<ORIGIN_MODEL> c13ga);

    <ORIGIN_MODEL> String startRankTask(String str, C13GR c13gr, List<? extends BaseRankModel<ORIGIN_MODEL>> list, C13GQ<ORIGIN_MODEL> c13gq);
}
