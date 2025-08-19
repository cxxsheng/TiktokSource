package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.070g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18343070g extends RecyclerView.Adapter<C18344070h> {
    public List<ImageModel> a;
    public View.OnClickListener b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<ImageModel> list = this.a;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public final void setData(List<ImageModel> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        if (this.a == null) {
            this.a = new ArrayList();
        }
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C18344070h(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d41c8, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C18344070h c18344070h = (C18344070h) viewHolder;
        if (!CollectionUtils.isEmpty(this.a) && i < ((ArrayList) this.a).size()) {
            ImageModel imageModel = (ImageModel) ((ArrayList) this.a).get(i);
            View.OnClickListener onClickListener = this.b;
            c18344070h.getClass();
            if (imageModel != null) {
                if (imageModel.getImageType() != 7 && imageModel.getImageType() != 50 && imageModel.getImageType() != 51 && imageModel.getImageType() != 52 && imageModel.getImageType() != 53 && imageModel.getImageType() != 5 && imageModel.getImageType() != 6) {
                    ImageUtil.LIZLLL(-1, -1, 0, c18344070h.b, imageModel, new ImageLoadListenerAdapter() { // from class: X.070i
                        /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
                        @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onLoadSuccess(com.bytedance.android.live.api.IImageModel r7, int r8, int r9, boolean r10) {
                            /*
                                r6 = this;
                                if (r9 <= 0) goto L8b
                                if (r8 <= 0) goto L8b
                                X.070h r0 = r1
                                android.widget.ImageView r0 = r0.b
                                android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
                                X.070h r1 = r1
                                int r0 = r1.a
                                r2.height = r0
                                int r8 = r8 * r0
                                int r8 = r8 / r9
                                r2.width = r8
                                android.widget.ImageView r0 = r1.b
                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
                                X.070h r0 = r1
                                android.widget.ImageView r5 = r0.b
                                r0.getClass()
                                java.lang.String r3 = "用户等级"
                                java.lang.String r0 = r7.getUri()     // Catch: java.lang.Exception -> L66
                                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L66
                                if (r0 == 0) goto L3a
                                java.lang.String r1 = r7.getUri()     // Catch: java.lang.Exception -> L66
                                java.lang.String r0 = "user_grade_level"
                                boolean r0 = r1.contains(r0)     // Catch: java.lang.Exception -> L66
                                if (r0 == 0) goto L85
                            L3a:
                                java.lang.String r0 = ".+_v\\d_(\\d+).png"
                                java.util.regex.Pattern r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Exception -> L66
                                java.lang.String r0 = r7.getUri()     // Catch: java.lang.Exception -> L66
                                java.util.regex.Matcher r2 = r1.matcher(r0)     // Catch: java.lang.Exception -> L66
                                boolean r0 = r2.find()     // Catch: java.lang.Exception -> L66
                                if (r0 == 0) goto L85
                                int r0 = r2.groupCount()     // Catch: java.lang.Exception -> L66
                                if (r0 <= 0) goto L85
                                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L66
                                r1.<init>(r3)     // Catch: java.lang.Exception -> L66
                                r0 = 1
                                java.lang.String r0 = r2.group(r0)     // Catch: java.lang.Exception -> L66
                                r1.append(r0)     // Catch: java.lang.Exception -> L66
                                java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L66
                                goto L87
                            L66:
                                r4 = move-exception
                                java.lang.String r3 = "c.b.a.li.ch.ui.use63"
                                java.lang.String r2 = "gdes1"
                                java.lang.String r1 = "java/lang/Exception"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                                java.lang.String r0 = "getDesc:"
                                r1.<init>(r0)
                                r1.append(r4)
                                java.lang.String r1 = r1.toString()
                                java.lang.String r0 = "UserFeatureLabelListAdapter"
                                com.bytedance.android.live.core.log.ALogger.e(r0, r1)
                            L85:
                                java.lang.String r1 = ""
                            L87:
                                r0 = 0
                                com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZIZ(r5, r1, r0)
                            L8b:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C18345070i.onLoadSuccess(com.bytedance.android.live.api.IImageModel, int, int, boolean):void");
                        }
                    }, true);
                    UIUtils.setClickListener(true, c18344070h.itemView, onClickListener);
                    c18344070h.itemView.setTag(imageModel);
                    return;
                }
                UIUtils.setViewVisibility(c18344070h.b, 8);
            }
        }
    }
}
