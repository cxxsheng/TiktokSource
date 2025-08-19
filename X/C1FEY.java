package X;

import Y.AObjectS17S0000000_8;
import Y.AObjectS18S0000000_9;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;

/* renamed from: X.1FEY, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FEY {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final String LJII;
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static final String LJIIJJI;
    public static final String LJIIL;
    public static final String LJIILIIL;
    public static final String LJIILJJIL;
    public static final String LJIILL;
    public static final String LJIILLIIL;
    public static final String LJIIZILJ;
    public static final String LJIJ;
    public static final String LJIJI;
    public static final String LJIJJ;
    public static final String LJIJJLI;
    public static final String LJIL;
    public static final String LJJ;
    public static final String LJJI;
    public static final String LJJIFFI;
    public static final String LJJII;
    public static final String LJJIII;
    public static final String LJJIIJ;
    public static final String LJJIIJZLJL;
    public static final String LJJIIZ;

    public static long LIZIZ() {
        return C2268221DjV.LIZ().LIZLLL().newDuetMaxDefaultDuration();
    }

    public static String LIZ() {
        try {
            if (KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "test_data", 0).getBoolean("sp_key_tools_dir_external", false)) {
                return (String) C19870712i6.LIZ(new AObjectS18S0000000_9(0), new AObjectS17S0000000_8(17));
            }
            return FileUtils.LJIIJJI(C2268221DjV.LIZIZ()) + "/";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho45", "gcre1tooroodir", "java/lang/Exception", ProfileManager.VERSION);
            Application application = ApplicationHolder.getApplication();
            Preconditions.checkNotNull(application);
            C2268221DjV.LIZ = application;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()) + "/";
        }
    }

    static {
        String strLIZ;
        C694470R5u.LIZ();
        if (ABManager.getInstance().getIntValue(true, "draft_fix_app_data_file_path", 31744, 0) != 0) {
            try {
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                if (applicationLIZIZ != null) {
                    strLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZIZ) + "/";
                } else {
                    Application application = ApplicationHolder.getApplication();
                    Preconditions.checkNotNull(application);
                    C2268221DjV.LIZ = application;
                    strLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()) + "/";
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho45", "getCreativeToolRootDirFixed", "java/lang/Exception", ProfileManager.VERSION);
                strLIZ = LIZ();
            }
        } else {
            strLIZ = LIZ();
        }
        LIZ = strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("tmp/");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZ);
        sb2.append("draft/");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strLIZ);
        sb3.append("image_edit/");
        LIZLLL = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strLIZ);
        sb4.append("shortvideo/draft/");
        LJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strLIZ);
        sb5.append("shortvideo/");
        LJFF = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strLIZ);
        sb6.append("shortvideo/shoot/tmp_mp4/");
        LJI = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(strLIZ);
        sb7.append("import/");
        LJII = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(strLIZ);
        sb8.append("aigc/");
        LJIIIIZZ = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(strLIZ);
        sb9.append("background_video/tmp/");
        StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(strLIZ);
        sb10.append("background_video/draft/");
        LJIIIZ = StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(strLIZ);
        sb11.append("origin_sound/");
        LJIIJ = StringBuilderCache.release(sb11);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(strLIZ);
        sb12.append("tmp_video/");
        LJIIJJI = StringBuilderCache.release(sb12);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append(strLIZ);
        sb13.append("save_local_video/");
        LJIIL = StringBuilderCache.release(sb13);
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append(strLIZ);
        sb14.append("parallel_upload/");
        LJIILIIL = StringBuilderCache.release(sb14);
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append(strLIZ);
        sb15.append("record_work_space");
        StringBuilderCache.release(sb15);
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append(strLIZ);
        sb16.append("shortvideo/videoedit/audiorecord/");
        StringBuilderCache.release(sb16);
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append(strLIZ);
        sb17.append("cache/");
        LJIILJJIL = StringBuilderCache.release(sb17);
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append(strLIZ);
        sb18.append("filters/");
        LJIILL = StringBuilderCache.release(sb18);
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append(strLIZ);
        sb19.append("effect/");
        StringBuilderCache.release(sb19);
        StringBuilder sb20 = StringBuilderCache.get();
        sb20.append(strLIZ);
        sb20.append("audio-effect/");
        LJIILLIIL = StringBuilderCache.release(sb20);
        StringBuilder sb21 = StringBuilderCache.get();
        sb21.append(strLIZ);
        sb21.append("music/");
        LJIIZILJ = StringBuilderCache.release(sb21);
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append(strLIZ);
        sb22.append("beauty-face/");
        StringBuilderCache.release(sb22);
        StringBuilder sb23 = StringBuilderCache.get();
        sb23.append(strLIZ);
        sb23.append("noCopyDraft/");
        StringBuilderCache.release(sb23);
        StringBuilder sb24 = StringBuilderCache.get();
        sb24.append(strLIZ);
        sb24.append("greenscreen/bg/");
        StringBuilderCache.release(sb24);
        StringBuilder sb25 = StringBuilderCache.get();
        sb25.append(strLIZ);
        sb25.append("compat_draft_track/");
        LJIJ = StringBuilderCache.release(sb25);
        StringBuilder sb26 = StringBuilderCache.get();
        sb26.append(strLIZ);
        sb26.append("resized/");
        LJIJI = StringBuilderCache.release(sb26);
        StringBuilder sb27 = StringBuilderCache.get();
        sb27.append(strLIZ);
        sb27.append("creator_weekly/");
        LJIJJ = StringBuilderCache.release(sb27);
        StringBuilder sb28 = StringBuilderCache.get();
        sb28.append(strLIZ);
        sb28.append("stream_edit");
        LJIJJLI = StringBuilderCache.release(sb28);
        StringBuilder sb29 = StringBuilderCache.get();
        sb29.append(strLIZ);
        sb29.append("preset");
        StringBuilderCache.release(sb29);
        StringBuilder sb30 = StringBuilderCache.get();
        sb30.append(strLIZ);
        sb30.append("music_stream_edit");
        LJIL = StringBuilderCache.release(sb30);
        StringBuilder sb31 = StringBuilderCache.get();
        sb31.append(strLIZ);
        sb31.append("origin_text_bg");
        LJJ = StringBuilderCache.release(sb31);
        StringBuilder sb32 = StringBuilderCache.get();
        sb32.append(strLIZ);
        sb32.append("moment_media/");
        LJJI = StringBuilderCache.release(sb32);
        StringBuilder sb33 = StringBuilderCache.get();
        sb33.append(strLIZ);
        sb33.append("font/");
        LJJIFFI = StringBuilderCache.release(sb33);
        StringBuilder sb34 = StringBuilderCache.get();
        sb34.append(strLIZ);
        sb34.append("cutsamezip/");
        LJJII = StringBuilderCache.release(sb34);
        StringBuilder sb35 = StringBuilderCache.get();
        sb35.append(strLIZ);
        sb35.append("concat_file/");
        LJJIII = StringBuilderCache.release(sb35);
        StringBuilder sb36 = StringBuilderCache.get();
        sb36.append(strLIZ);
        sb36.append("ktv_image/");
        LJJIIJ = StringBuilderCache.release(sb36);
        StringBuilder sb37 = StringBuilderCache.get();
        sb37.append(strLIZ);
        sb37.append("ktv_video/");
        LJJIIJZLJL = StringBuilderCache.release(sb37);
        StringBuilder sb38 = StringBuilderCache.get();
        sb38.append(strLIZ);
        sb38.append("ktv_mv/");
        LJJIIZ = StringBuilderCache.release(sb38);
        StringBuilder sb39 = StringBuilderCache.get();
        sb39.append(strLIZ);
        sb39.append("recommend_frame_upload/");
        StringBuilderCache.release(sb39);
        FileUtils.ensureDirExists(new File(strLIZ));
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(C542850LAq.LJII(str));
        return StringBuilderCache.release(sb);
    }
}
