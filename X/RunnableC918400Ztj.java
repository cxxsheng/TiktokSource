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

/* renamed from: X.0Ztj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918400Ztj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public RunnableC918400Ztj(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws ParseException {
        int previewShowCount;
        long previewShowCount2;
        int previewShowCount3;
        long jLIZJ;
        ArrayList arrayList = new ArrayList();
        String string = PreviewFeedFeatureInterceptor.b.LJI().getString("preview_show_count", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(PreviewFeedFeatureInterceptor.c);
            List<JsonItemHelper.PreviewShowPvItem> listLJ = JsonHelper.LJ(string, JsonItemType.PREVIEW_SHOW_PV_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                int previewShowCount4 = 0;
                if (!z) {
                    previewShowCount3 = 0;
                    previewShowCount = 0;
                    for (JsonItemHelper.PreviewShowPvItem previewShowPvItem : listLJ) {
                        if (Intrinsics.areEqual(previewShowPvItem.getDate(), strLIZIZ)) {
                            previewShowPvItem.setPreviewShowCount(previewShowPvItem.getPreviewShowCount() + 1);
                            arrayList.add(JsonHelper.LJFF(previewShowPvItem));
                            previewShowCount = previewShowPvItem.getPreviewShowCount();
                            previewShowCount3 += previewShowPvItem.getPreviewShowCount();
                            previewShowCount4 = 1;
                        } else {
                            previewShowCount3 += previewShowPvItem.getPreviewShowCount();
                            arrayList.add(JsonHelper.LJFF(previewShowPvItem));
                        }
                    }
                    if (previewShowCount4 == 0) {
                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.PreviewShowPvItem(strLIZIZ, 1)));
                        previewShowCount3++;
                        previewShowCount = 1;
                    }
                    previewShowCount2 = 0;
                } else {
                    previewShowCount = 0;
                    previewShowCount2 = 0;
                    for (JsonItemHelper.PreviewShowPvItem previewShowPvItem2 : listLJ) {
                        previewShowCount2 += previewShowPvItem2.getPreviewShowCount();
                        String date = previewShowPvItem2.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ, PreviewFeedFeatureInterceptor.c);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(previewShowPvItem2));
                            previewShowCount4 += previewShowPvItem2.getPreviewShowCount();
                        }
                        if (TimeUtils.LIZ(jLIZJ, PreviewFeedFeatureInterceptor.c) <= 1) {
                            previewShowCount = previewShowPvItem2.getPreviewShowCount();
                        }
                    }
                    previewShowCount3 = previewShowCount4;
                }
                FeatureManager featureManager = FeatureManager.LIZ;
                Integer numValueOf = Integer.valueOf(previewShowCount);
                FeatureType featureType = FeatureType.DYNAMIC;
                featureManager.LJIILL("preview_show_pv_today", numValueOf, featureType);
                featureManager.LJIILL("preview_show_pv_week_avg", Integer.valueOf(previewShowCount3 / FeatureManager.LJIIIIZZ), featureType);
                PreviewFeedFeatureInterceptor previewFeedFeatureInterceptor = PreviewFeedFeatureInterceptor.b;
                IKevaOrSpHelper iKevaOrSpHelperLJI = previewFeedFeatureInterceptor.LJI();
                String string2 = arrayList.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iKevaOrSpHelperLJI.put("preview_show_count", string2);
                long jMax = Math.max(previewShowCount2, previewFeedFeatureInterceptor.LJI().getLong("key_live_preview_show_total_count", 0L));
                if (z) {
                    previewFeedFeatureInterceptor.LJI().put("key_live_preview_show_total_count", Long.valueOf(jMax));
                    featureManager.LJIILL("live_preview_show_total_count", Long.valueOf(jMax), FeatureType.DYNAMIC);
                } else {
                    long j = jMax + 1;
                    previewFeedFeatureInterceptor.LJI().put("key_live_preview_show_total_count", Long.valueOf(j));
                    featureManager.LJIILL("live_preview_show_total_count", Long.valueOf(j), FeatureType.DYNAMIC);
                }
            }
        }
    }
}
