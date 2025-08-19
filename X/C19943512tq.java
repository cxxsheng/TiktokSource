package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19943512tq extends AbstractC19939812tF {
    public boolean LJIILL;
    public WeakReference<Aweme> LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // X.AbstractC19939812tF
    public final Aweme LJIIIZ() {
        WeakReference<Aweme> weakReference = this.LJIILLIIL;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.AbstractC19939812tF
    public final ConcurrentHashMap<String, Object> LJIIJ() {
        Object objOpt;
        Object objOpt2;
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LJ;
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        Aweme awemeLJIIIZ = LJIIIZ();
        if (awemeLJIIIZ != null && !this.LJIIZILJ) {
            synchronized (this) {
                if (!this.LJIIZILJ) {
                    ConcurrentHashMap<String, Object> concurrentHashMap2 = new ConcurrentHashMap<>();
                    this.LJ = concurrentHashMap2;
                    JSONObject metaJson = awemeLJIIIZ.getMetaJson();
                    if (metaJson != null) {
                        Iterator<String> itKeys = metaJson.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object objOpt3 = metaJson.opt(next);
                            if (objOpt3 != null) {
                                concurrentHashMap2.put(next, objOpt3);
                            }
                        }
                    }
                    JSONObject videoTagsV2Json = awemeLJIIIZ.getVideoTagsV2Json();
                    if (videoTagsV2Json != null) {
                        Iterator<String> itKeys2 = videoTagsV2Json.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            JSONObject jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject(next2);
                            if (jSONObjectOptJSONObject != null && (objOpt2 = jSONObjectOptJSONObject.opt("tag_id")) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("tagv2_");
                                sb.append(next2);
                                concurrentHashMap2.put(StringBuilderCache.release(sb), objOpt2);
                            }
                            if (jSONObjectOptJSONObject != null && (objOpt = jSONObjectOptJSONObject.opt("prob")) != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("tagv2_");
                                sb2.append(next2);
                                sb2.append("_prob");
                                concurrentHashMap2.put(StringBuilderCache.release(sb2), objOpt);
                            }
                        }
                    }
                }
                this.LJIIZILJ = true;
            }
        }
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19943512tq(String aidKey) {
        super(aidKey);
        Intrinsics.checkNotNullParameter(aidKey, "aidKey");
    }

    @Override // X.AbstractC19939812tF
    public final void LJIIL(Aweme aweme) {
        int iIntValue;
        float f;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.LJIILL) {
            return;
        }
        this.LJIILL = true;
        if (MLConstants.debug) {
            System.currentTimeMillis();
        }
        this.LJIILLIIL = new WeakReference<>(aweme);
        this.LIZ.put("video_type", Integer.valueOf(aweme.getAwemeType()));
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            this.LIZ.put("like_cnt", Long.valueOf(statistics.getDiggCount()));
            this.LIZ.put("comment_cnt", Long.valueOf(statistics.getCommentCount()));
            this.LIZ.put("collect_cnt", Long.valueOf(statistics.getCollectCount()));
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LIZ;
        Video video = aweme.getVideo();
        if (video != null) {
            iIntValue = video.getDuration();
        } else {
            Integer num = aweme.duration;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        concurrentHashMap.put("video_duration", Integer.valueOf(iIntValue));
        User author = aweme.getAuthor();
        if (author != null) {
            ConcurrentHashMap<String, Object> concurrentHashMap2 = this.LIZ;
            if (C19315810an.LIZIZ(author)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            concurrentHashMap2.put("followed", Float.valueOf(f));
        }
    }
}
