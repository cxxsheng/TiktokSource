package X;

import android.content.Context;
import android.util.Size;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.scene.VideoScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Yzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896560Yzb implements InterfaceC864560Xp5<C1207240hPb<AiVideoCardInfo>, C866660XsT> {
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0Yzd] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0UjJ] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0YYd] */
    @Override // X.InterfaceC864560Xp5
    public final C866660XsT LIZ(C1207240hPb<AiVideoCardInfo> c1207240hPb) {
        AiContainerScene aiContainerScene;
        String strOptString;
        Aweme aweme;
        final C896570Yzc c896570Yzc;
        String id;
        String strOptString2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        JSONObject jSONObject;
        final C1207240hPb<AiVideoCardInfo> sourceModel = c1207240hPb;
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        C896600Yzf c896600Yzf = sourceModel.e;
        final Map<String, Boolean> map = null;
        if (c896600Yzf != null) {
            aiContainerScene = c896600Yzf.LIZIZ;
        } else {
            aiContainerScene = null;
        }
        if (aiContainerScene != AiContainerScene.VISION_GENERAL_AI || (jSONObject = sourceModel.p) == null || (strOptString = jSONObject.optString("enter_from")) == null) {
            strOptString = "search_result";
        }
        AiVideoCardInfo aiVideoCardInfo = sourceModel.c;
        if (aiVideoCardInfo != null) {
            aweme = aiVideoCardInfo.getAweme();
        } else {
            aweme = null;
        }
        final Context context = sourceModel.a;
        final C896600Yzf c896600Yzf2 = sourceModel.e;
        FeedStructModel feedStructModel = sourceModel.d;
        if (feedStructModel != null) {
            int containerGap = (int) (feedStructModel.getContainerGap() / 2.0f);
            c896570Yzc = new C896570Yzc(containerGap, containerGap);
        } else {
            c896570Yzc = new C896570Yzc(0, 0);
        }
        ?? r10 = new InterfaceC866730Xsa(context, c896600Yzf2, c896570Yzc) { // from class: X.0Yzd
            public final Context LIZ;
            public final C896600Yzf LIZIZ;
            public final C896570Yzc LIZJ;

            public final int LIZJ(AvailableWindowSize availableWindowSize) {
                if (SearchAiFoldAndPadUtils.LIZJ()) {
                    float f = 1.0f;
                    if (availableWindowSize == null) {
                        Context context2 = this.LIZ;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        float fLIZ = SearchAiFoldAndPadUtils.LIZ(Float.valueOf(DuxWindowAdaptManager.LJII(context2).getWidth()));
                        if (fLIZ > 0.0f) {
                            f = fLIZ;
                        }
                        return MathKt__MathJVMKt.roundToInt(r2.LIZJ * f);
                    }
                    float fLIZ2 = SearchAiFoldAndPadUtils.LIZ(Float.valueOf(availableWindowSize.getWidth()));
                    if (fLIZ2 > 0.0f) {
                        f = fLIZ2;
                    }
                    return MathKt__MathJVMKt.roundToInt(availableWindowSize.LIZJ * f);
                }
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                Context context3 = this.LIZ;
                duxWindowAdaptManager.getClass();
                return DuxWindowAdaptManager.LJII(context3).LIZJ;
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x004d A[PHI: r1
              0x004d: PHI (r1v1 int) = (r1v0 int), (r1v6 int) binds: [B:31:0x004a, B:21:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0055 A[PHI: r3
              0x0055: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:36:0x0052, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC866730Xsa
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.util.Size LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, com.bytedance.dux.window.bean.AvailableWindowSize r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "aweme"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    int r5 = r7.LIZJ(r9)
                    X.0Yzf r6 = r7.LIZIZ
                    r4 = 0
                    if (r6 == 0) goto L51
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L51
                    int r3 = r0.LIZ
                L14:
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L55
                    int r0 = r0.LJI
                L1a:
                    int r3 = r3 + r0
                    X.0Yzc r2 = r7.LIZJ
                    int r0 = r2.LIZ
                    int r3 = r3 + r0
                    if (r6 == 0) goto L4f
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L4f
                    int r0 = r0.LIZJ
                L28:
                    int r3 = r3 + r0
                    if (r6 == 0) goto L49
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L49
                    int r1 = r0.LIZIZ
                L31:
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L4d
                    int r0 = r0.LJII
                L37:
                    int r1 = r1 + r0
                    int r0 = r2.LIZIZ
                    int r1 = r1 + r0
                    if (r6 == 0) goto L43
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L43
                    int r4 = r0.LIZLLL
                L43:
                    int r1 = r1 + r4
                    android.util.Size r0 = LIZLLL(r5, r3, r1, r8)
                    return r0
                L49:
                    r1 = 0
                    if (r6 == 0) goto L4d
                    goto L31
                L4d:
                    r0 = 0
                    goto L37
                L4f:
                    r0 = 0
                    goto L28
                L51:
                    r3 = 0
                    if (r6 == 0) goto L55
                    goto L14
                L55:
                    r0 = 0
                    goto L1a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C896580Yzd.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.bytedance.dux.window.bean.AvailableWindowSize):android.util.Size");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x004d A[PHI: r1
              0x004d: PHI (r1v1 int) = (r1v0 int), (r1v6 int) binds: [B:31:0x004a, B:21:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0055 A[PHI: r3
              0x0055: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:36:0x0052, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC866730Xsa
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.util.Size LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, com.bytedance.dux.window.bean.AvailableWindowSize r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "aweme"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    int r5 = r7.LIZJ(r9)
                    X.0Yzf r6 = r7.LIZIZ
                    r4 = 0
                    if (r6 == 0) goto L51
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L51
                    int r3 = r0.LIZ
                L14:
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L55
                    int r0 = r0.LJI
                L1a:
                    int r3 = r3 + r0
                    X.0Yzc r2 = r7.LIZJ
                    int r0 = r2.LIZ
                    int r3 = r3 + r0
                    if (r6 == 0) goto L4f
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L4f
                    int r0 = r0.LIZJ
                L28:
                    int r3 = r3 + r0
                    if (r6 == 0) goto L49
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L49
                    int r1 = r0.LIZIZ
                L31:
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L4d
                    int r0 = r0.LJII
                L37:
                    int r1 = r1 + r0
                    int r0 = r2.LIZIZ
                    int r1 = r1 + r0
                    if (r6 == 0) goto L43
                    X.0Yze r0 = r6.LIZ
                    if (r0 == 0) goto L43
                    int r4 = r0.LIZLLL
                L43:
                    int r1 = r1 + r4
                    android.util.Size r0 = LIZLLL(r5, r3, r1, r8)
                    return r0
                L49:
                    r1 = 0
                    if (r6 == 0) goto L4d
                    goto L31
                L4d:
                    r0 = 0
                    goto L37
                L4f:
                    r0 = 0
                    goto L28
                L51:
                    r3 = 0
                    if (r6 == 0) goto L55
                    goto L14
                L55:
                    r0 = 0
                    goto L1a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C896580Yzd.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.bytedance.dux.window.bean.AvailableWindowSize):android.util.Size");
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c896570Yzc, "parentDisplayContext");
                this.LIZ = context;
                this.LIZIZ = c896600Yzf2;
                this.LIZJ = c896570Yzc;
            }

            public static Size LIZLLL(int i, int i2, int i3, Aweme aweme2) {
                boolean z;
                int i4;
                float f;
                List<ImageUrlStruct> list;
                float height = 0.0f;
                if (aweme2.isMultiImage() && (list = aweme2.images) != null) {
                    for (ImageUrlStruct imageUrlStruct : list) {
                        Intrinsics.checkNotNullExpressionValue(imageUrlStruct, "next(...)");
                        ImageUrlStruct imageUrlStruct2 = imageUrlStruct;
                        float f2 = (imageUrlStruct2.height * 1.0f) / imageUrlStruct2.width;
                        if (f2 > height) {
                            height = f2;
                        }
                    }
                } else {
                    if (aweme2.getVideo() != null) {
                        height = r1.getHeight() / r1.getWidth();
                    }
                }
                if (height < 0.5625f) {
                    i4 = i - (i2 + i3);
                    f = i4 * 0.5625f;
                } else {
                    if (height >= 0.5625f && height < 1.0f) {
                        i4 = i - (i2 + i3);
                    } else {
                        if (1.0f <= height && height <= 1.3333334f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i4 = (int) ((i - (i2 + i3)) * 0.69f);
                        if (!z) {
                            f = i4 * 1.3333334f;
                        }
                    }
                    f = i4 * height;
                }
                return new Size(i4, (int) f);
            }
        };
        VideoScene videoScene = VideoScene.AI_CHAT;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject2 = sourceModel.p;
        if (jSONObject2 != null && (strOptString9 = jSONObject2.optString("enter_from")) != null) {
            linkedHashMap.put("enter_from", strOptString9);
        }
        JSONObject jSONObject3 = sourceModel.p;
        if (jSONObject3 != null && (strOptString8 = jSONObject3.optString("impr_id")) != null) {
            linkedHashMap.put("impr_id", strOptString8);
        }
        JSONObject jSONObject4 = sourceModel.p;
        if (jSONObject4 != null && (strOptString7 = jSONObject4.optString("search_id")) != null) {
            linkedHashMap.put("search_id", strOptString7);
        }
        JSONObject jSONObject5 = sourceModel.p;
        if (jSONObject5 != null && (strOptString6 = jSONObject5.optString("log_pb")) != null) {
            linkedHashMap.put("log_pb", strOptString6);
        }
        JSONObject jSONObject6 = sourceModel.p;
        if (jSONObject6 != null && (strOptString5 = jSONObject6.optString("rank")) != null) {
            linkedHashMap.put("rank", strOptString5);
        }
        JSONObject jSONObject7 = sourceModel.p;
        if (jSONObject7 != null && (strOptString4 = jSONObject7.optString("search_keyword")) != null) {
            linkedHashMap.put("search_keyword", strOptString4);
        }
        JSONObject jSONObject8 = sourceModel.p;
        if (jSONObject8 != null && (strOptString3 = jSONObject8.optString("search_result_id")) != null) {
            linkedHashMap.put("search_result_id", strOptString3);
        }
        JSONObject jSONObject9 = sourceModel.p;
        if (jSONObject9 != null && (jSONArrayOptJSONArray = jSONObject9.optJSONArray("sub_result")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
            String strOptString10 = jSONObjectOptJSONObject.optString("aladdin_rank");
            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
            linkedHashMap.put("aladdin_rank", strOptString10);
            String strOptString11 = jSONObjectOptJSONObject.optString("list_item_id");
            Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
            linkedHashMap.put("list_item_id", strOptString11);
            String strOptString12 = jSONObjectOptJSONObject.optString("list_result_type");
            Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
            linkedHashMap.put("list_result_type", strOptString12);
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("second_sub_result");
            if (jSONArrayOptJSONArray2 != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) != null) {
                String strOptString13 = jSONObjectOptJSONObject2.optString("search_third_item_id");
                Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                linkedHashMap.put("search_third_item_id", strOptString13);
                String strOptString14 = jSONObjectOptJSONObject2.optString("entity_type");
                Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
                linkedHashMap.put("entity_type", strOptString14);
            }
        }
        JSONObject jSONObject10 = sourceModel.p;
        if (jSONObject10 != null && (strOptString2 = jSONObject10.optString("token_type")) != null) {
            linkedHashMap.put("token_type", strOptString2);
        }
        linkedHashMap.put("is_aladdin", ProfileManager.VERSION);
        C1207490hQ0.LJ(sourceModel, linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        linkedHashMap2.put("pipeline_version", ProfileManager.VERSION);
        linkedHashMap.put("search_params", GsonUtil.toJson(linkedHashMap2));
        ?? r9 = new InterfaceC872300Y3t() { // from class: X.0YYd
            @Override // X.InterfaceC872300Y3t
            public final /* synthetic */ Object getAdapter() {
                return null;
            }

            @Override // X.InterfaceC872300Y3t
            public final /* synthetic */ Fragment getContainerFragment() {
                return null;
            }

            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                return "key_search_ai";
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                return sourceModel.a;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                Fragment fragment = sourceModel.b;
                if (fragment != null && !fragment.isDetached()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                Fragment fragment = sourceModel.b;
                if (fragment != null && fragment.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && sourceModel.b.getUserVisibleHint()) {
                    return true;
                }
                return false;
            }
        };
        InterfaceC1207410hPs interfaceC1207410hPs = sourceModel.i;
        if (interfaceC1207410hPs != null) {
            FeedStructModel feedStructModel2 = sourceModel.d;
            if (feedStructModel2 != null) {
                id = feedStructModel2.getId();
            } else {
                id = null;
            }
            C1207430hPu c1207430hPuLIZIZ = interfaceC1207410hPs.LIZIZ(id);
            if (c1207430hPuLIZIZ != null) {
                map = c1207430hPuLIZIZ.LIZLLL;
            }
        }
        return new C866660XsT(aweme, strOptString, r9, r10, videoScene, linkedHashMap, new InterfaceC784550UjK<C866660XsT>(map) { // from class: X.0UjJ
            public final Map<String, Boolean> LIZ;
            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("search_result_show", "video_play_finish");

            {
                this.LIZ = map;
            }

            @Override // X.InterfaceC784550UjK
            public final boolean LIZ(Object obj, String eventName) {
                Map<String, Boolean> map2;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (this.LIZIZ.contains(eventName) && (map2 = this.LIZ) != null && Intrinsics.areEqual(map2.get(eventName), Boolean.TRUE)) {
                    return true;
                }
                Map<String, Boolean> map3 = this.LIZ;
                if (map3 == null) {
                    return false;
                }
                map3.put(eventName, Boolean.TRUE);
                return false;
            }
        });
    }
}
