package X;

import com.bytedance.keva.Keva;

/* renamed from: X.0dbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061100dbt {
    public static final Keva LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;

    static {
        Keva repo = Keva.getRepo("repo_recommend_comment_panel_show");
        LIZ = repo;
        repo.getInt("auto_recommend_show_without_click_times", 0);
        repo.getInt("auto_recommend_cannot_show_times", 0);
        LIZIZ = repo.getInt("input_search_key_show_without_click_times", 0);
        int i = repo.getInt("input_search_key_cannot_show_times", 0);
        LIZJ = i;
        LIZLLL = LIZIZ;
        LJ = i;
    }
}
