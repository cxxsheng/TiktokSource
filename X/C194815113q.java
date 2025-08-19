package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.digg.model.LikeUsersResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.113q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194815113q implements InterfaceC194812113n {
    public C194814113p LIZ;
    public InterfaceC194816113r LIZIZ;
    public boolean LIZJ;
    public CharSequence LIZLLL = AppContextManager.INSTANCE.getApplicationContext().getText(R.string.__res_0x7f112b44).toString();
    public final HashSet<String> LJ = new HashSet<>();
    public boolean LJFF;

    @Override // X.InterfaceC194812113n
    public final void LIZIZ(Throwable throwable, boolean z) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!z) {
            InterfaceC194816113r interfaceC194816113r = this.LIZIZ;
            if (interfaceC194816113r != null) {
                interfaceC194816113r.cL(throwable);
                return;
            }
            return;
        }
        InterfaceC194816113r interfaceC194816113r2 = this.LIZIZ;
        if (interfaceC194816113r2 == null) {
            return;
        }
        interfaceC194816113r2.d6(throwable);
    }

    @Override // X.InterfaceC194812113n
    public final void LIZ(LikeUsersResponse response, boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        boolean z4;
        CharSequence string;
        Intrinsics.checkNotNullParameter(response, "response");
        String strLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
        if (strLJJLIIIJLLLLLLLZ == null) {
            strLJJLIIIJLLLLLLLZ = "";
        }
        int iLJJLIIJ = response.LJJLIIJ();
        int iLJJLJLI = response.LJJLJLI();
        int iLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        String strLJJLL = response.LJJLL();
        boolean z5 = true;
        if (!this.LIZJ) {
            if (TextUtils.isEmpty(strLJJLIIIJLLLLLLLZ) && iLJJLIIJ == -1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                if (!TextUtils.isEmpty(strLJJLIIIJLLLLLLLZ) && iLJJLIIJ != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.LIZJ = z4;
                if (z4) {
                    InterfaceC194816113r interfaceC194816113r = this.LIZIZ;
                    if (interfaceC194816113r == null || (string = interfaceC194816113r.dR(iLJJLIIJ, strLJJLIIIJLLLLLLLZ)) == null) {
                        string = AppContextManager.INSTANCE.getApplicationContext().getText(R.string.__res_0x7f11b656).toString();
                    }
                    this.LIZLLL = string;
                }
            } else {
                if (iLJJLJLI != 1 && iLJJLIIIJLJLI <= 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.LIZJ = z3;
                if (z3) {
                    if (strLJJLL == null || strLJJLL.length() == 0) {
                        strLJJLL = AppContextManager.INSTANCE.getApplicationContext().getText(R.string.__res_0x7f11b656).toString();
                    }
                    this.LIZLLL = strLJJLL;
                }
            }
        }
        this.LJFF = response.getHasMore();
        List<User> listLJJZZIII = response.LJJZZIII();
        if ((listLJJZZIII == null || listLJJZZIII.isEmpty()) && !z) {
            InterfaceC194816113r interfaceC194816113r2 = this.LIZIZ;
            if (interfaceC194816113r2 != null) {
                interfaceC194816113r2.Cx(response.getHasMore(), this.LIZJ, this.LIZLLL, response.LJJZZI());
            }
            InterfaceC194816113r interfaceC194816113r3 = this.LIZIZ;
            if (interfaceC194816113r3 != null) {
                if (response.LJJZ() <= 0) {
                    z5 = false;
                }
                interfaceC194816113r3.Wn(z5);
                return;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<User> listLJJZZIII2 = response.LJJZZIII();
        if (listLJJZZIII2 != null && !listLJJZZIII2.isEmpty()) {
            arrayList = new ArrayList();
            for (User user : listLJJZZIII2) {
                String uid = user.getUid();
                if (uid != null && !this.LJ.contains(uid)) {
                    this.LJ.add(uid);
                    arrayList.add(user);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C19445810vl(1000, (User) it.next(), 12));
        }
        if (!z) {
            InterfaceC194816113r interfaceC194816113r4 = this.LIZIZ;
            if (interfaceC194816113r4 != null) {
                interfaceC194816113r4.Fp(arrayList2, response.getHasMore(), this.LIZJ, this.LIZLLL, response.LJJZZI());
            }
        } else {
            InterfaceC194816113r interfaceC194816113r5 = this.LIZIZ;
            if (interfaceC194816113r5 != null) {
                interfaceC194816113r5.Sh(this.LIZLLL, arrayList2, response.getHasMore(), this.LIZJ);
            }
        }
        InterfaceC194816113r interfaceC194816113r6 = this.LIZIZ;
        if (interfaceC194816113r6 != null) {
            if (response.LJJZ() <= 0) {
                z5 = false;
            }
            interfaceC194816113r6.Wn(z5);
        }
    }

    public final void LIZJ(int i, String awemeAid, String likeUserIds) {
        Intrinsics.checkNotNullParameter(awemeAid, "awemeAid");
        Intrinsics.checkNotNullParameter(likeUserIds, "likeUserIds");
        C194814113p c194814113p = this.LIZ;
        if (c194814113p != null && c194814113p.LJ) {
            return;
        }
        this.LJFF = false;
        this.LIZJ = false;
        this.LIZLLL = AppContextManager.INSTANCE.getApplicationContext().getText(R.string.__res_0x7f112b44).toString();
        this.LJ.clear();
        InterfaceC194816113r interfaceC194816113r = this.LIZIZ;
        if (interfaceC194816113r != null) {
            interfaceC194816113r.onLoadLikeUserLoading();
        }
        C194814113p c194814113p2 = this.LIZ;
        if (c194814113p2 != null) {
            c194814113p2.LIZLLL = null;
            c194814113p2.LJ = true;
            c194814113p2.LIZ(i, 0L, 0L, null, awemeAid, likeUserIds);
        }
    }

    public final void LIZLLL(int i, Integer num, String awemeAid, String likeUserIds) {
        long maxCursor;
        long minCursor;
        Intrinsics.checkNotNullParameter(awemeAid, "awemeAid");
        Intrinsics.checkNotNullParameter(likeUserIds, "likeUserIds");
        if (this.LJFF) {
            C194814113p c194814113p = this.LIZ;
            if (c194814113p != null && c194814113p.LJ) {
                return;
            }
            InterfaceC194816113r interfaceC194816113r = this.LIZIZ;
            if (interfaceC194816113r != null) {
                interfaceC194816113r.Qh();
            }
            C194814113p c194814113p2 = this.LIZ;
            if (c194814113p2 == null) {
                return;
            }
            c194814113p2.LJ = true;
            LikeUsersResponse likeUsersResponse = c194814113p2.LIZLLL;
            if (likeUsersResponse != null) {
                maxCursor = likeUsersResponse.getMaxCursor();
            } else {
                maxCursor = 0;
            }
            LikeUsersResponse likeUsersResponse2 = c194814113p2.LIZLLL;
            if (likeUsersResponse2 != null) {
                minCursor = likeUsersResponse2.getMinCursor();
            } else {
                minCursor = 0;
            }
            c194814113p2.LIZ(i, maxCursor, minCursor, num, awemeAid, likeUserIds);
        }
    }
}
