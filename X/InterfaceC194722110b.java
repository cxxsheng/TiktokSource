package X;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* renamed from: X.110b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC194722110b {
    int LIZ(String str);

    void LIZIZ(BaseNotice baseNotice);

    void LIZJ(int i, INoticeMobParams iNoticeMobParams);

    List<BaseNotice> LIZLLL();

    void LJ(BaseNotice baseNotice, INoticeMobParams iNoticeMobParams);

    void LJFF(int i, BaseNotice baseNotice);

    void LJI(C2236401CYh c2236401CYh);

    void addDisposable(Disposable disposable);

    List<BaseNotice> getData();

    void notifyDataSetChanged();
}
