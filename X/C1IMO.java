package X;

import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1IMO, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IMO {
    public SharePrefCacheItem<Integer> LIZ;
    public SharePrefCacheItem<String> LIZIZ;
    public SharePrefCacheItem<String> LIZJ;
    public SharePrefCacheItem<Boolean> LIZLLL;
    public SharePrefCacheItem<Boolean> LJ;
    public SharePrefCacheItem<Boolean> LJFF;
    public SharePrefCacheItem<Integer> LJI;
    public SharePrefCacheItem<String> LJII;
    public SharePrefCacheItem<String> LJIIIIZZ;
    public SharePrefCacheItem<String> LJIIIZ;
    public SharePrefCacheItem<Integer> LJIIJ;
    public SharePrefCacheItem<Integer> LJIIJJI;
    public SharePrefCacheItem<Boolean> LJIIL;
    public SharePrefCacheItem<Integer> LJIILIIL;
    public C284580Ayr<Integer> LJIILJJIL;
    public C284580Ayr<Integer> LJIILL;
    public SharePrefCacheItem<String> LJIILLIIL;
    public SharePrefCacheItem<String> LJIIZILJ;
    public SharePrefCacheItem<Set<String>> LJIJ;
    public SharePrefCacheItem<Boolean> LJIJI;
    public SharePrefCacheItem<Long> LJIJJ;
    public SharePrefCacheItem<Boolean> LJIJJLI;
    public SharePrefCacheItem<Integer> LJIL;
    public SharePrefCacheItem<Boolean> LJJ;
    public SharePrefCacheItem<Integer> LJJI;
    public SharePrefCacheItem<Long> LJJIFFI;
    public SharePrefCacheItem<Boolean> LJJII;
    public SharePrefCacheItem<Boolean> LJJIII;
    public SharePrefCacheItem<Boolean> LJJIIJ;
    public SharePrefCacheItem<Boolean> LJJIIJZLJL;
    public SharePrefCacheItem<Boolean> LJJIIZ;
    public SharePrefCacheItem<Set<String>> LJJIIZI;
    public SharePrefCacheItem<Set<String>> LJJIJ;
    public SharePrefCacheItem<Set<String>> LJJIJIIJI;
    public SharePrefCacheItem<Boolean> LJJIJIIJIL;
    public SharePrefCacheItem<Boolean> LJJIJIL;
    public SharePrefCacheItem<Integer> LJJIJL;
    public SharePrefCacheItem<Integer> LJJIJLIJ;
    public SharePrefCacheItem<Integer> LJJIL;
    public SharePrefCacheItem<Integer> LJJIZ;
    public SharePrefCacheItem<String> LJJJ;
    public SharePrefCacheItem<Boolean> LJJJI;
    public SharePrefCacheItem<Boolean> LJJJIL;
    public SharePrefCacheItem<Boolean> LJJJJ;
    public SharePrefCacheItem<String> LJJJJI;
    public C284580Ayr LJJJJIZL;
    public SharePrefCacheItem<Integer> LJJJJJ;

    public final SharePrefCacheItem<Integer> LIZ() {
        if (this.LJJJJJ == null) {
            this.LJJJJJ = new SharePrefCacheItem<>("data_saver", 0);
        }
        return this.LJJJJJ;
    }

    public final SharePrefCacheItem<Integer> LIZIZ() {
        if (this.LJJIZ == null) {
            this.LJJIZ = new SharePrefCacheItem<>("download_check_status", 1);
        }
        return this.LJJIZ;
    }

    public final SharePrefCacheItem<String> LIZJ() {
        if (this.LJIIZILJ == null) {
            this.LJIIZILJ = new SharePrefCacheItem<>("draft_business_goods", "");
        }
        return this.LJIIZILJ;
    }

    public final SharePrefCacheItem<Integer> LIZLLL() {
        if (this.LJJIJL == null) {
            this.LJJIJL = new SharePrefCacheItem<>("edit_cover_tip_show_time", 0);
        }
        return this.LJJIJL;
    }

    public final SharePrefCacheItem<Boolean> LJ() {
        if (this.LJJIJIL == null) {
            this.LJJIJIL = new SharePrefCacheItem<>("enable_shopping_total", Boolean.FALSE);
        }
        return this.LJJIJIL;
    }

    public final SharePrefCacheItem<Boolean> LJFF() {
        if (this.LJIJJLI == null) {
            this.LJIJJLI = new SharePrefCacheItem<>("has_shown_anti_addiction_tip_today", Boolean.FALSE);
        }
        return this.LJIJJLI;
    }

    public final SharePrefCacheItem<Boolean> LJI() {
        if (this.LJJIIJZLJL == null) {
            this.LJJIIJZLJL = new SharePrefCacheItem<>("is_force_minor", Boolean.FALSE);
        }
        return this.LJJIIJZLJL;
    }

    public final SharePrefCacheItem<Boolean> LJII() {
        if (this.LJJIIZ == null) {
            this.LJJIIZ = new SharePrefCacheItem<>("need_to_show_force_teens_mode_dialog", Boolean.FALSE);
        }
        return this.LJJIIZ;
    }

    public final SharePrefCacheItem<String> LJIIIIZZ() {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new SharePrefCacheItem<>("negative_share_entry", "weixin_moments");
        }
        return this.LJIIIZ;
    }

    public final SharePrefCacheItem<Integer> LJIIJ() {
        if (this.LJIIJ == null) {
            this.LJIIJ = new SharePrefCacheItem<>("pic_qrcode_recognition_switch", 1);
        }
        return this.LJIIJ;
    }

    public final SharePrefCacheItem<Set<String>> LJIIL() {
        if (this.LJJIJIIJI == null) {
            this.LJJIJIIJI = new SharePrefCacheItem<>("share_H5_url_white_list", new HashSet());
        }
        return this.LJJIJIIJI;
    }

    public final SharePrefCacheItem<Set<String>> LJIILIIL() {
        if (this.LJJIIZI == null) {
            this.LJJIIZI = new SharePrefCacheItem<>("share_url_long_white_list", new HashSet());
        }
        return this.LJJIIZI;
    }

    public final SharePrefCacheItem<Set<String>> LJIILJJIL() {
        if (this.LJJIJ == null) {
            this.LJJIJ = new SharePrefCacheItem<>("share_url_short_white_list", new HashSet());
        }
        return this.LJJIJ;
    }

    public final SharePrefCacheItem<Integer> LJIILL() {
        if (this.LJJI == null) {
            this.LJJI = new SharePrefCacheItem<>("teens_mode_dialog_show_times", 0);
        }
        return this.LJJI;
    }

    public final SharePrefCacheItem<Integer> LJIILLIIL() {
        if (this.LJIILIIL == null) {
            this.LJIILIIL = new SharePrefCacheItem<>("is_first_launch_to_show_guide", 0);
        }
        return this.LJIILIIL;
    }

    public final C284580Ayr<Integer> LJIIIZ() {
        if (this.LJIILL == null) {
            this.LJIILL = new C284580Ayr<>(Integer.class, "other_profile_landing_tabs", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{20, 4, 3, 0, 32, 17, 14, 15, 23, 2, 22, 7, 9, 5}));
        }
        return this.LJIILL;
    }

    public final C284580Ayr<Integer> LJIIJJI() {
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = new C284580Ayr<>(Integer.class, "self_profile_landing_tabs", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{20, 4, 3, 0, 32, 17, 14, 15, 10, 19, 16, 7, 9, 2, 22, 5, 18}));
        }
        return this.LJIILJJIL;
    }
}
