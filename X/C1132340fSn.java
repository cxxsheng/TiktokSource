package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132340fSn {

    @SerializedName("bubble_text")
    public final String LIZ;

    @SerializedName("begin_text_show_seconds")
    public final int LIZIZ;

    @SerializedName("bubble_text_lines")
    public final int LIZJ;

    @SerializedName("text")
    public final String LIZLLL;

    @SerializedName("boost_ratio")
    public final int LJ;

    @SerializedName("next_boost_ratio")
    public final int LJFF;

    @SerializedName("original_score_amount")
    public final int LJI;

    @SerializedName("activity_label")
    public final String LJII;

    @SerializedName("send_money_amount")
    public final int LJIIIIZZ;

    @SerializedName("bonus_round")
    public final int LJIIIZ;

    @SerializedName("click_jump_schema")
    public final String LJIIJ;

    @SerializedName("target_position")
    public final int LJIIJJI;

    @SerializedName("task_id")
    public final int LJIIL;

    @SerializedName("task_key")
    public final String LJIILIIL;

    @SerializedName("watch_time")
    public final int LJIILJJIL;

    @SerializedName("award_amount")
    public final int LJIILL;

    @SerializedName("bubble_kind")
    public final int LJIILLIIL;

    public final String LIZ() {
        return this.LJII;
    }

    public final int LIZIZ() {
        return this.LJIILL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJIILLIIL;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final int LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final int LJIIL() {
        return this.LJIIJJI;
    }

    public final int LJIILIIL() {
        return this.LJIIL;
    }

    public final String LJIILJJIL() {
        return this.LJIILIIL;
    }

    public final String LJIILL() {
        return this.LIZLLL;
    }

    public final int LJIILLIIL() {
        return this.LJIILJJIL;
    }

    public C1132340fSn() {
        this("", 0, 0, "", 1, 1, 0, "", -1, -1, "", 0, 0, "", 0, 0, 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bubble_text=");
        sb2.append(this.LIZ);
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("begin_text_show_seconds=");
        sb3.append(this.LIZIZ);
        sb3.append(',');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("bubble_text_lines=");
        sb4.append(this.LIZJ);
        sb4.append(',');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("text=");
        sb5.append(this.LIZLLL);
        sb5.append(',');
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("boost_ratio=");
        sb6.append(this.LJ);
        sb6.append(',');
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("next_boost_ratio=");
        sb7.append(this.LJFF);
        sb7.append(',');
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("original_score_amount=");
        sb8.append(this.LJI);
        sb8.append(',');
        sb.append(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("activity_label=");
        sb9.append(this.LJII);
        sb9.append(',');
        sb.append(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("send_money_amount=");
        sb10.append(this.LJIIIIZZ);
        sb10.append(',');
        sb.append(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("bonus_round=");
        sb11.append(this.LJIIIZ);
        sb11.append(',');
        sb.append(StringBuilderCache.release(sb11));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("click_jump_schema=");
        sb12.append(this.LJIIJ);
        sb12.append(',');
        sb.append(StringBuilderCache.release(sb12));
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("target_position=");
        sb13.append(this.LJIIJJI);
        sb13.append(',');
        sb.append(StringBuilderCache.release(sb13));
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("task_id=");
        sb14.append(this.LJIIL);
        sb14.append(',');
        sb.append(StringBuilderCache.release(sb14));
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("task_key=");
        sb15.append(this.LJIILIIL);
        sb15.append(',');
        sb.append(StringBuilderCache.release(sb15));
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append("watch_time=");
        sb16.append(this.LJIILJJIL);
        sb16.append(',');
        sb.append(StringBuilderCache.release(sb16));
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append("award_amount=");
        sb17.append(this.LJIILL);
        sb17.append(',');
        sb.append(StringBuilderCache.release(sb17));
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("bubble_kind=");
        sb18.append(this.LJIILLIIL);
        sb.append(StringBuilderCache.release(sb18));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1132340fSn(String bubbleText, int i, int i2, String text, int i3, int i4, int i5, String activityLabel, int i6, int i7, String clickJumpSchema, int i8, int i9, String taskKey, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(activityLabel, "activityLabel");
        Intrinsics.checkNotNullParameter(clickJumpSchema, "clickJumpSchema");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        this.LIZ = bubbleText;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = text;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = activityLabel;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
        this.LJIIJ = clickJumpSchema;
        this.LJIIJJI = i8;
        this.LJIIL = i9;
        this.LJIILIIL = taskKey;
        this.LJIILJJIL = i10;
        this.LJIILL = i11;
        this.LJIILLIIL = i12;
    }
}
