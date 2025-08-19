package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205139158s implements ISocialNoticeService {
    public static final C205139158s LIZIZ = new C205139158s();
    public final /* synthetic */ ISocialNoticeService LIZ = SocialNoticeServiceImpl.LJJIJLIJ();

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final C158F LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final String LIZJ(int i) {
        return this.LIZ.LIZJ(i);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC1861480yQp LIZLLL(int i, BaseNotice baseNotice, String str) {
        return this.LIZ.LIZLLL(i, baseNotice, str);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final C159P LJ(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LJ(context, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final String LJFF(String str) {
        return this.LIZ.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC205114157t LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJII(InterfaceC20462214vJ interfaceC20462214vJ) {
        this.LIZ.LJII(interfaceC20462214vJ);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC205125158e LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIIIZ(String str) {
        this.LIZ.LJIIIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIIJ(MultiNoticeResponse multiNoticeResponse) {
        this.LIZ.LJIIJ(multiNoticeResponse);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AnonymousClass1594 LJIIJJI(int i, BaseNotice notice, Context context, int i2) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIJJI(i, notice, context, i2);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Fragment LJIIL(Bundle bundle) {
        return this.LIZ.LJIIL(bundle);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIILIIL(Context context, int i, int i2, String str, Intent extraIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraIntent, "extraIntent");
        this.LIZ.LJIILIIL(context, i, i2, str, extraIntent);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIILJJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJIILJJIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIILL(Message message, NoticeList noticeList) {
        this.LIZ.LJIILL(message, noticeList);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final INoticeMobParams LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final boolean LJIIZILJ(int i) {
        return this.LIZ.LJIIZILJ(i);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Set<Integer> LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC19343310fE LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final String LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC205124158d LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Fragment LJIL(String str, String str2, String str3, String str4, INoticeMobParams iNoticeMobParams, boolean z, Function0 function0) {
        return this.LIZ.LJIL(str, str2, str3, str4, iNoticeMobParams, z, function0);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC1255000ied LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJI(TextView countView) {
        Intrinsics.checkNotNullParameter(countView, "countView");
        this.LIZ.LJJI(countView);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC2241121Cgt LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final boolean LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AnonymousClass1593 LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC1861480yQp LJJIIJ(int i) {
        return this.LIZ.LJJIIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC19335310dw LJJIIJZLJL(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJIIJZLJL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC2241981CiH LJJIIZ(C19437410uP params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LJJIIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Fragment LJJIIZI(Bundle bundle) {
        return this.LIZ.LJJIIZI(bundle);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJIJ() {
        this.LIZ.LJJIJ();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC1078110e3K LJJIJIIJI() {
        return this.LIZ.LJJIJIIJI();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC1861480yQp LJJIJIIJIL(int i) {
        return this.LIZ.LJJIJIIJIL(i);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJIJIL(int i, String str, String str2) {
        this.LIZ.LJJIJIL(i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJIJL(int i, String str, String str2, String str3, String str4, INoticeMobParams iNoticeMobParams, Function0<Unit> function0) {
        this.LIZ.LJJIJL(i, str, str2, str3, str4, iNoticeMobParams, function0);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final boolean isBlockIncentiveSendEntrance() {
        return this.LIZ.isBlockIncentiveSendEntrance();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final boolean removeReadAwemeId(int i, String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return this.LIZ.removeReadAwemeId(i, awemeId);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void setCouldReduceUnreadDotCountAwemeIds(int i, Set<String> awemeIds) {
        Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
        this.LIZ.setCouldReduceUnreadDotCountAwemeIds(i, awemeIds);
    }
}
