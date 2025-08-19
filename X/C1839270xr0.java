package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.Conversation;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService;
import com.ss.android.ugc.aweme.im.internal.GroupTempDependAbilityServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839270xr0 implements IGroupTempDependAbilityService {
    public static final C1839270xr0 LIZIZ = new C1839270xr0();
    public final /* synthetic */ IGroupTempDependAbilityService LIZ;

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC375380Egv LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LIZJ(TextView textView, IMContact user, String keyword) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ.LIZJ(textView, user, keyword);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LIZLLL(Activity activity, EnterRelationParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LIZLLL(activity, params);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC1836820xn3 LJ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final List LJFF(String keyword, List searchList, boolean z) {
        Intrinsics.checkNotNullParameter(searchList, "searchList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return this.LIZ.LJFF(keyword, searchList, z);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJI(TextView textView, IMContact user, String keyword) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ.LJI(textView, user, keyword);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final boolean LJII(FragmentActivity activity, Conversation conversation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJII(activity, conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIIIIZZ(Context context, Long l, boolean z, Function1<? super C1835810xlQ, Unit> function1) {
        this.LIZ.LJIIIIZZ(context, l, z, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIIIZ(C556930Lm4 sharedAlbumMediaStruct) {
        Intrinsics.checkNotNullParameter(sharedAlbumMediaStruct, "sharedAlbumMediaStruct");
        this.LIZ.LJIIIZ(sharedAlbumMediaStruct);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIIJ(int i) {
        this.LIZ.LJIIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC1755020vf7 LJIIJJI(Object obj) {
        return this.LIZ.LJIIJJI(obj);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIIL(int i, String str) {
        this.LIZ.LJIIL(i, str);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILIIL(FragmentActivity context, EnterRelationParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJIILIIL(context, params);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILJJIL(BaseBottomShareDialog dialog, C1839010xqa invitePasswordParams, Function0 onSuccess) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.LIZ.LJIILJJIL(dialog, invitePasswordParams, onSuccess);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILL(String conversationId, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ.LJIILL(conversationId, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIILLIIL(CreateGroupParams params, Function1<? super AbstractC1838200xpH, Unit> createGroupCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
        this.LIZ.LJIILLIIL(params, createGroupCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final InterfaceC1837500xo9 LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final Fragment LJIJ(int i, String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.LIZ.LJIJ(i, conversationId, z);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIJI(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.LIZ.LJIJI(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIJJ(String str, String str2) {
        this.LIZ.LJIJJ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJIJJLI(FragmentActivity activity, C1839010xqa invitePasswordParams, PasswordDetail passwordDetail) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        this.LIZ.LJIJJLI(activity, invitePasswordParams, passwordDetail);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final boolean LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJ() {
        this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final int LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJIFFI(Activity activity, int i, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJJIFFI(activity, i, str);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJII(String conversationId, String str, Integer num, FragmentManager fragmentManager, boolean z, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ.LJJII(conversationId, str, num, fragmentManager, z, i);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final BottomSheetDialogFragment LJJIII(Conversation conversation, String initText) {
        Intrinsics.checkNotNullParameter(initText, "initText");
        return this.LIZ.LJJIII(conversation, initText);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final void LJJIIJ(Context context, String str) {
        this.LIZ.LJJIIJ(context, str);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final float getBigFontScale() {
        return this.LIZ.getBigFontScale();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final Object getGroupActionCheck(Integer num, Integer num2, Integer num3, Continuation<? super C097D> continuation) {
        return this.LIZ.getGroupActionCheck(num, num2, num3, continuation);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.temp.IGroupTempDependAbilityService
    public final Object getGroupPanelInfo(long j, String str, Boolean bool, Continuation<? super C0MS1> continuation) {
        return this.LIZ.getGroupPanelInfo(j, str, bool, continuation);
    }

    public C1839270xr0() {
        IGroupTempDependAbilityService iGroupTempDependAbilityServiceLJJIIJZLJL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGroupTempDependAbilityService.class, false);
        if (serviceFromMap != null) {
            iGroupTempDependAbilityServiceLJJIIJZLJL = (IGroupTempDependAbilityService) serviceFromMap;
        } else {
            iGroupTempDependAbilityServiceLJJIIJZLJL = GroupTempDependAbilityServiceImpl.LJJIIJZLJL();
        }
        this.LIZ = iGroupTempDependAbilityServiceLJJIIJZLJL;
    }
}
