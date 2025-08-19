package X;

import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.logInterceptor.PreviewFeedFeatureInterceptor;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.TimeUtils;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918450Zto implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public RunnableC918450Zto(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws ParseException {
        int previewClickCount;
        int previewClickCount2;
        long jLIZJ;
        ArrayList arrayList = new ArrayList();
        String string = PreviewFeedFeatureInterceptor.b.LJI().getString("preview_click_count", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(PreviewFeedFeatureInterceptor.c);
            List<JsonItemHelper.PreviewClickPvItem> listLJ = JsonHelper.LJ(string, JsonItemType.PREVIEW_CLICK_PV_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                int previewClickCount3 = 0;
                if (!z) {
                    previewClickCount = 0;
                    previewClickCount2 = 0;
                    for (JsonItemHelper.PreviewClickPvItem previewClickPvItem : listLJ) {
                        if (Intrinsics.areEqual(previewClickPvItem.getDate(), strLIZIZ)) {
                            previewClickPvItem.setPreviewClickCount(previewClickPvItem.getPreviewClickCount() + 1);
                            arrayList.add(JsonHelper.LJFF(previewClickPvItem));
                            previewClickCount2 = previewClickPvItem.getPreviewClickCount();
                            previewClickCount += previewClickPvItem.getPreviewClickCount();
                            previewClickCount3 = 1;
                        } else {
                            previewClickCount += previewClickPvItem.getPreviewClickCount();
                            arrayList.add(JsonHelper.LJFF(previewClickPvItem));
                        }
                    }
                    if (previewClickCount3 == 0) {
                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.PreviewClickPvItem(strLIZIZ, 1)));
                        previewClickCount++;
                        previewClickCount2 = 1;
                    }
                } else {
                    previewClickCount = 0;
                    for (JsonItemHelper.PreviewClickPvItem previewClickPvItem2 : listLJ) {
                        String date = previewClickPvItem2.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ, PreviewFeedFeatureInterceptor.c);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(previewClickPvItem2));
                            previewClickCount += previewClickPvItem2.getPreviewClickCount();
                        }
                        if (TimeUtils.LIZ(jLIZJ, PreviewFeedFeatureInterceptor.c) <= 1) {
                            previewClickCount3 = previewClickPvItem2.getPreviewClickCount();
                        }
                    }
                    previewClickCount2 = previewClickCount3;
                }
                FeatureManager featureManager = FeatureManager.LIZ;
                Integer numValueOf = Integer.valueOf(previewClickCount2);
                FeatureType featureType = FeatureType.DYNAMIC;
                featureManager.LJIILL("preview_click_pv_today", numValueOf, featureType);
                featureManager.LJIILL("preview_click_pv_week_avg", Integer.valueOf(previewClickCount / FeatureManager.LJIIIIZZ), featureType);
                IKevaOrSpHelper iKevaOrSpHelperLJI = PreviewFeedFeatureInterceptor.b.LJI();
                String string2 = arrayList.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iKevaOrSpHelperLJI.put("preview_click_count", string2);
            }
        }
    }
}
