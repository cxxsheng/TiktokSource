package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService;
import com.bytedance.android.livesdkapi.depend.model.live.imagerecognition.StreamRecognitionResponse;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.android.livesdkapi.imagerecognition.ScaleConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624620sGn {
    public static final Map<Integer, ImageRecognitionBusiness> LIZ = new HashMap();

    public static void LIZ(int i, final ImageRecognitionBusiness business) {
        List<Integer> listLJFF;
        Intrinsics.checkNotNullParameter(business, "business");
        if (!C1624610sGm.LIZJ().LIZ() || ((listLJFF = C1624610sGm.LIZJ().LJFF()) != null && listLJFF.contains(Integer.valueOf(i)))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene ");
            sb.append(i);
            sb.append(" is disabled");
            C0B0F.LIZ(StringBuilderCache.release(sb));
            return;
        }
        ((HashMap) LIZ).put(Integer.valueOf(i), new ImageRecognitionBusiness(business) { // from class: X.0sGk
            public final ImageRecognitionBusiness LIZ;

            @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
            public final ScaleConfig getScaleConfig() {
                return this.LIZ.getScaleConfig();
            }

            {
                Intrinsics.checkNotNullParameter(business, "business");
                this.LIZ = business;
            }

            @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
            public final ImageRecognitionButton provide(ImageRecognitionEntry entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                ImageRecognitionButton imageRecognitionButtonProvide = this.LIZ.provide(entry);
                if (imageRecognitionButtonProvide != null) {
                    return new ImageRecognitionButton(imageRecognitionButtonProvide, entry) { // from class: X.06v2
                        public final ImageRecognitionButton LIZ;
                        public final ImageRecognitionEntry LIZIZ;
                        public final int LIZJ;
                        public final int LIZLLL;
                        public final int LJ;

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final int getDescRes() {
                            return this.LIZLLL;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final int getIconRes() {
                            return this.LJ;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final int getScene() {
                            return this.LIZJ;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final boolean canShow() {
                            return this.LIZ.canShow();
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final boolean canShowRedDot() {
                            return this.LIZ.canShowRedDot();
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final void onHide() {
                            this.LIZ.onHide();
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final void onShow() {
                            this.LIZ.onShow();
                            int i2 = this.LIZJ;
                            ImageRecognitionEntry entry2 = this.LIZIZ;
                            Intrinsics.checkNotNullParameter(entry2, "entry");
                            C1138104Qm.LIZ(i2, entry2, "livesdk_identify_object_button_show");
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final String getBtmToken(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            return this.LIZ.getBtmToken(v);
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final void onClick(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            String btmToken = this.LIZ.getBtmToken(v);
                            IImageRecognitionService iImageRecognitionService = (IImageRecognitionService) ServiceManager.getService(IImageRecognitionService.class);
                            if (iImageRecognitionService != null) {
                                iImageRecognitionService.recognize(this.LIZ.getScene(), this.LIZIZ, btmToken);
                            }
                            this.LIZ.onClick(v);
                            int i2 = this.LIZJ;
                            ImageRecognitionEntry entry2 = this.LIZIZ;
                            Intrinsics.checkNotNullParameter(entry2, "entry");
                            C1138104Qm.LIZ(i2, entry2, "livesdk_identify_object_button_click");
                        }

                        {
                            Intrinsics.checkNotNullParameter(imageRecognitionButtonProvide, "button");
                            Intrinsics.checkNotNullParameter(entry, "entry");
                            this.LIZ = imageRecognitionButtonProvide;
                            this.LIZIZ = entry;
                            this.LIZJ = imageRecognitionButtonProvide.getScene();
                            this.LIZLLL = imageRecognitionButtonProvide.getDescRes();
                            this.LJ = imageRecognitionButtonProvide.getIconRes();
                        }
                    };
                }
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
            public final void onInjectExtra(Context context, ImageRecognitionEntry entry, StreamRecognitionResponse res, Map<String, Object> extra) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                Intrinsics.checkNotNullParameter(res, "res");
                Intrinsics.checkNotNullParameter(extra, "extra");
                this.LIZ.onInjectExtra(context, entry, res, extra);
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register business for scene ");
        sb2.append(i);
        C0B0F.LIZIZ(StringBuilderCache.release(sb2));
    }
}
