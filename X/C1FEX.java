package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.1FEX, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FEX {
    public static final int LIZ = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a88);
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.LJIIL(C704300RdB.LIZIZ()));
        sb.append("/");
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("teen_tmp/");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("draft/");
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("import/");
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        sb5.append("background_video/tmp/");
        LIZLLL = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease);
        sb6.append("background_video/draft/");
        StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(strRelease);
        sb7.append("origin_sound/");
        LJ = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(strRelease);
        sb8.append("tmp_video/");
        LJFF = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(strRelease);
        sb9.append("parallel_upload/");
        LJI = StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(strRelease);
        sb10.append("record_work_space");
        StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(strRelease);
        sb11.append("shortvideo/videoedit/audiorecord/");
        StringBuilderCache.release(sb11);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(strRelease);
        sb12.append("cache/");
        StringBuilderCache.release(sb12);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append(strRelease);
        sb13.append("filters/");
        StringBuilderCache.release(sb13);
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append(strRelease);
        sb14.append("audio-effect/");
        StringBuilderCache.release(sb14);
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append(strRelease);
        sb15.append("music/");
        StringBuilderCache.release(sb15);
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append(strRelease);
        sb16.append("beauty-face/");
        StringBuilderCache.release(sb16);
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append(strRelease);
        sb17.append("noCopyDraft/");
        StringBuilderCache.release(sb17);
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append(strRelease);
        sb18.append("resized/");
        StringBuilderCache.release(sb18);
        FileHelper.LIZLLL(new File(strRelease));
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ);
        sb.append(LIZIZ(str));
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
