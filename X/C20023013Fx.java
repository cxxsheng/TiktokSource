package X;

import com.bytedance.dolphin_api.rerank.model.FieldType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20023013Fx {
    public FieldType LIZ;
    public FieldType LIZIZ;
    public FieldType LIZJ;
    public boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public C20023013Fx(String dolphinIdField, String feedStatusField, String feedDataField, String feedActionDataField, String feedCandidateDataField, String recentFeedListField, String asyncGetFeedField) {
        Intrinsics.checkNotNullParameter(dolphinIdField, "dolphinIdField");
        Intrinsics.checkNotNullParameter(feedStatusField, "feedStatusField");
        Intrinsics.checkNotNullParameter(feedDataField, "feedDataField");
        Intrinsics.checkNotNullParameter(feedActionDataField, "feedActionDataField");
        Intrinsics.checkNotNullParameter(feedCandidateDataField, "feedCandidateDataField");
        Intrinsics.checkNotNullParameter(recentFeedListField, "recentFeedListField");
        Intrinsics.checkNotNullParameter(asyncGetFeedField, "asyncGetFeedField");
        this.LJ = dolphinIdField;
        this.LJFF = feedStatusField;
        this.LJI = feedDataField;
        this.LJII = feedActionDataField;
        this.LJIIIIZZ = feedCandidateDataField;
        this.LJIIIZ = recentFeedListField;
        this.LJIIJ = asyncGetFeedField;
        FieldType fieldType = FieldType.DEFAULT;
        this.LIZ = fieldType;
        this.LIZIZ = fieldType;
        this.LIZJ = fieldType;
    }
}
