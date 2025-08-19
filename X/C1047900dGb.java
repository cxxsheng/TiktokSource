package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0dGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047900dGb {
    public final C1047910dGc LIZ;

    public C1047900dGb() {
        C1047910dGc c1047910dGc = new C1047910dGc(new C1046960dF5[0]);
        C1046960dF5 c1046960dF5 = new C1046960dF5("", "", new ArrayList());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c1046960dF5.LIZLLL(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1109e4));
        c1046960dF5.LJFF("comment_mgt_char");
        c1046960dF5.LJ(CollectionsKt__CollectionsKt.mutableListOf(new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a04), "all_comment", true, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a0f), "not_replied", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a0e), "question", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a0d), "disturb", false, 0, "", "")));
        C1046960dF5 c1046960dF52 = new C1046960dF5("", "", new ArrayList());
        c1046960dF52.LIZLLL(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a03));
        c1046960dF52.LJFF("comment_mgt_people");
        c1046960dF52.LJ(CollectionsKt__CollectionsKt.mutableListOf(new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a04), "all_relation", true, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a12), "friend", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a11), "following", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a10), "fans", false, 0, "", "")));
        C1046960dF5 c1046960dF53 = new C1046960dF5("", "", new ArrayList());
        c1046960dF53.LIZLLL("sort");
        c1046960dF53.LJFF("comment_mgt_sort");
        c1046960dF53.LJ(CollectionsKt__CollectionsKt.mutableListOf(new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a15), "latest", true, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a14), "earliest", false, 1, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a13), "like", false, 2, "", "")));
        c1047910dGc.LIZIZ(new C1046960dF5[]{c1046960dF5, c1046960dF52, c1046960dF53});
        this.LIZ = c1047910dGc;
    }
}
