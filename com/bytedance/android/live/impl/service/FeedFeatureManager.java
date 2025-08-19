package com.bytedance.android.live.impl.service;

import X.C08EE;
import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeedFeatureManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS103S1000000_4;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.ALambdaS36S2000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class FeedFeatureManager implements IFeedFeatureManager {
    public static final FeedFeatureManager LIZ = new FeedFeatureManager();
    public static final List<String> LIZIZ = LIVE_FEATURE_CONFIG.INSTANCE.getValue().getFeedFeatureProducerList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(366));

    @Override // com.bytedance.android.live.feature.api.IFeedFeatureManager
    public final JSONObject getFeature(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        List<String> list = LIZIZ;
        if (list == null) {
            return null;
        }
        String strRemovePrefix = StringsKt__StringsKt.removePrefix(featureName, (CharSequence) "aweme_");
        Iterator<String> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(next);
            sb.append('_');
            if (StringsKt__StringsJVMKt.startsWith$default(strRemovePrefix, StringBuilderCache.release(sb), false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(next);
                sb2.append('_');
                JSONObject jSONObjectLIZ = LIZ(next, StringsKt__StringsKt.removePrefix(strRemovePrefix, (CharSequence) StringBuilderCache.release(sb2)), null);
                try {
                    boolean z = C08EE.LIZ;
                    C08EE.LIZJ("LFM-FeedFeatureManager", new ALambdaS181S1100000_4(strRemovePrefix, jSONObjectLIZ, 3));
                    FeatureManager.LIZ.LJIILL(featureName, jSONObjectLIZ, FeatureType.DYNAMIC);
                    return jSONObjectLIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.im.se.fee50", "gfea", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z2 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeedFeatureManager", new ALambdaS181S1100000_4(strRemovePrefix, e, 4));
                    return null;
                }
            }
        }
    }

    public static Number LIZIZ(String producerName, String featureName) {
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        IMiddlewareHostAction.ILiveFeedFeatureProducer iLiveFeedFeatureProducer = (IMiddlewareHostAction.ILiveFeedFeatureProducer) LIZJ.getValue();
        if (iLiveFeedFeatureProducer != null) {
            return iLiveFeedFeatureProducer.LIZJ(producerName, featureName);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.Number, java.lang.Object] */
    @Override // com.bytedance.android.live.feature.api.IFeedFeatureManager
    public final <T> T getFeature(String featureName, T t2) {
        T t3;
        Object obj;
        ?? r2;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        List<String> list = LIZIZ;
        if (list == null) {
            return null;
        }
        String strRemovePrefix = StringsKt__StringsKt.removePrefix(featureName, (CharSequence) "aweme_");
        if (t2 instanceof Number) {
            for (String str : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                if (StringsKt__StringsJVMKt.startsWith$default(strRemovePrefix, StringBuilderCache.release(sb), false, 2, null)) {
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append('_');
                        r2 = (T) LIZIZ(str, StringsKt__StringsKt.removePrefix(strRemovePrefix, (CharSequence) StringBuilderCache.release(sb2)));
                        boolean z = C08EE.LIZ;
                        C08EE.LIZJ("LFM-FeedFeatureManager", new ALambdaS181S1100000_4(strRemovePrefix, (Number) r2, 5));
                        FeatureManager.LIZ.LJIILL(featureName, r2, FeatureType.DYNAMIC);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.im.se.fee50", "gfea", "java/lang/Exception", ProfileManager.VERSION);
                        boolean z2 = C08EE.LIZ;
                        C08EE.LIZIZ("LFM-FeedFeatureManager", new ALambdaS181S1100000_4(strRemovePrefix, e, 6));
                    }
                    if (!(r2 instanceof Object)) {
                        return null;
                    }
                    return r2;
                }
            }
        } else if (t2 instanceof String) {
            for (String producerName : list) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(producerName);
                sb3.append('_');
                if (StringsKt__StringsJVMKt.startsWith$default(strRemovePrefix, StringBuilderCache.release(sb3), false, 2, null)) {
                    try {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(producerName);
                        sb4.append('_');
                        String featureName2 = StringsKt__StringsKt.removePrefix(strRemovePrefix, (CharSequence) StringBuilderCache.release(sb4));
                        Intrinsics.checkNotNullParameter(producerName, "producerName");
                        Intrinsics.checkNotNullParameter(featureName2, "featureName");
                        IMiddlewareHostAction.ILiveFeedFeatureProducer iLiveFeedFeatureProducer = (IMiddlewareHostAction.ILiveFeedFeatureProducer) LIZJ.getValue();
                        if (iLiveFeedFeatureProducer != null) {
                            obj = (T) iLiveFeedFeatureProducer.LIZIZ(producerName, featureName2);
                        } else {
                            obj = (T) null;
                        }
                        boolean z3 = C08EE.LIZ;
                        C08EE.LIZJ("LFM-FeedFeatureManager", new ALambdaS36S2000000_4(strRemovePrefix, (String) obj, 1));
                        FeatureManager.LIZ.LJIILL(featureName, obj, FeatureType.DYNAMIC);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.im.se.fee50", "gfea", "java/lang/Exception", ProfileManager.VERSION);
                        boolean z4 = C08EE.LIZ;
                        C08EE.LIZIZ("LFM-FeedFeatureManager", new ALambdaS181S1100000_4(strRemovePrefix, e2, 7));
                    }
                    if (obj instanceof Object) {
                        return (T) obj;
                    }
                    return null;
                }
            }
        } else {
            if (t2 instanceof JSONObject) {
                try {
                    t3 = (T) getFeature(featureName);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.im.se.fee50", "gfea", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z5 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeedFeatureManager", new ALambdaS103S1000000_4(strRemovePrefix, 0));
                }
                if (!(t3 instanceof Object)) {
                    return null;
                }
                return t3;
            }
            Iterator<String> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(next);
                sb5.append('_');
                if (StringsKt__StringsJVMKt.startsWith$default(strRemovePrefix, StringBuilderCache.release(sb5), false, 2, null)) {
                    try {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(next);
                        sb6.append('_');
                        T t4 = (T) getFeature(next, StringsKt__StringsKt.removePrefix(strRemovePrefix, (CharSequence) StringBuilderCache.release(sb6)), null);
                        boolean z6 = C08EE.LIZ;
                        C08EE.LIZJ("LFM-FeedFeatureManager", new ALambdaS181S1100000_4(strRemovePrefix, t4, 8));
                        FeatureManager.LIZ.LJIILL(featureName, t4, FeatureType.DYNAMIC);
                        if (t4 != null) {
                            return t4;
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.l.im.se.fee50", "gfea", "java/lang/Exception", ProfileManager.VERSION);
                        boolean z7 = C08EE.LIZ;
                        C08EE.LIZIZ("LFM-FeedFeatureManager", new ALambdaS181S1100000_4(strRemovePrefix, e4, 9));
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.feature.api.IFeedFeatureManager
    public final JSONObject LIZ(String producerName, String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        IMiddlewareHostAction.ILiveFeedFeatureProducer iLiveFeedFeatureProducer = (IMiddlewareHostAction.ILiveFeedFeatureProducer) LIZJ.getValue();
        if (iLiveFeedFeatureProducer != null) {
            return iLiveFeedFeatureProducer.LIZ(producerName, featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.android.live.feature.api.IFeedFeatureManager
    public final Object getFeature(String producerName, String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        IMiddlewareHostAction.ILiveFeedFeatureProducer iLiveFeedFeatureProducer = (IMiddlewareHostAction.ILiveFeedFeatureProducer) LIZJ.getValue();
        if (iLiveFeedFeatureProducer != null) {
            return iLiveFeedFeatureProducer.getFeature(producerName, featureName, jSONObject);
        }
        return null;
    }
}
