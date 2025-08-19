package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.AvatarCollectionLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0MFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569590MFm extends BasicViewHolder<C0MK9> {
    public static final int Z4;
    public static final int a5;
    public final AbstractC1714740uc9 M4;
    public final AdapterController<Message> N4;
    public final int O4;
    public SmartImageView P4;
    public DuxTextView Q4;
    public DuxTextView R4;
    public DuxTextView S4;
    public DuxImageView T4;
    public AvatarCollectionLayout U4;
    public DuxTextView V4;
    public View W4;
    public FrameLayout X4;
    public final HashSet<String> Y4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Z4 = eCDensityUtil.getDp(168);
        a5 = eCDensityUtil.getDp(264);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            q4(view);
            return;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        q4(itemView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C569590MFm(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.O4 = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        this.Y4 = new HashSet<>();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.N4 = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
    }

    public final void o4(List list) {
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherViewHolder, avatars.size=");
        if (list != null) {
            objValueOf = Integer.valueOf(list.size());
        } else {
            objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        sb.append(objValueOf);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty()) {
            AvatarCollectionLayout avatarCollectionLayout = this.U4;
            if (avatarCollectionLayout != null) {
                C569610MFo c569610MFo = new C569610MFo();
                c569610MFo.LIZ = UExKt.LIZIZ(36);
                c569610MFo.LIZIZ = UExKt.LIZIZ(29);
                c569610MFo.LIZJ = UExKt.LIZIZ(2);
                c569610MFo.LIZLLL = 4;
                c569610MFo.LJ = UExKt.LIZIZ(15);
                c569610MFo.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
                c569610MFo.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000");
                avatarCollectionLayout.LIZ(list, c569610MFo);
                avatarCollectionLayout.setVisibility(0);
                return;
            }
            return;
        }
        AvatarCollectionLayout avatarCollectionLayout2 = this.U4;
        if (avatarCollectionLayout2 != null) {
            avatarCollectionLayout2.setVisibility(8);
        }
    }

    public final void q4(View view) {
        this.P4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc8);
        this.Q4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_2_res_0x7f0a1315);
        this.R4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdf);
        this.S4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fa9);
        this.T4 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fa__res_0x7f0a26e3);
        this.U4 = (AvatarCollectionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfw);
        this.V4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x77);
        this.X4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ods);
        this.W4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fcj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void onUserUpdate(C1853250yDY event) {
        ShootTogetherContent shootTogetherContent;
        List<CollaboratePhotosUserInfo> userInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onUserUpdate(event);
        AvatarCollectionLayout avatarCollectionLayout = this.U4;
        if (avatarCollectionLayout != null && avatarCollectionLayout.getVisibility() == 0 && this.Y4.contains(event.LIZ)) {
            this.Y4.remove(event.LIZ);
            T t2 = this.v2;
            ArrayList arrayList = null;
            if (t2 != 0 && (shootTogetherContent = (ShootTogetherContent) t2.LIZIZ) != null && (userInfo = shootTogetherContent.getUserInfo()) != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : userInfo) {
                    if (hashSet.add(((CollaboratePhotosUserInfo) obj).getUid())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    CollaboratePhotosUserInfo collaboratePhotosUserInfo = (CollaboratePhotosUserInfo) it.next();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(collaboratePhotosUserInfo.getUid());
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ShootTogetherViewHolder-onUserUpdate";
                    arrayList3.add(IMUserRepository.LJIILJJIL(userRequestParam, null));
                }
                arrayList = arrayList3;
            }
            o4(arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFp
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void p4(ShootTogetherContent shootTogetherContent, int i, boolean z) {
        String strLJIILIIL;
        String strLJIILJJIL;
        String title;
        String strLJIILL;
        String backImageUrl;
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        C569600MFn c569600MFnLJ = ShootTogetherHelper.LJ(i, shootTogetherContent.getMixPhotoWaitGenerateText(), z);
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(c569600MFnLJ.LIZIZ, "{0}", "%s", false, 4, (Object) null), "{1}", "%s", false, 4, (Object) null);
        Object[] objArr = new Object[2];
        Object playProgressNumerator = shootTogetherContent.getPlayProgressNumerator();
        Object obj = "0";
        if (playProgressNumerator == null) {
            playProgressNumerator = "0";
        }
        objArr[0] = playProgressNumerator;
        Integer playProgressDenominator = shootTogetherContent.getPlayProgressDenominator();
        if (playProgressDenominator != null) {
            obj = playProgressDenominator;
        }
        objArr[1] = obj;
        String str = String.format(strReplace$default, Arrays.copyOf(objArr, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SmartImageView smartImageView = this.P4;
        if (smartImageView != null) {
            C569720MFz c569720MFzLIZJ = ShootTogetherHelper.LIZJ(i);
            C555440Ljf c555440Ljf = new C555440Ljf(smartImageView);
            c555440Ljf.LIZ("cause_ShootTogetherViewHolder");
            int i2 = a5;
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = i2;
            frescoLoadParams.LJFF = Z4;
            StyleInfo styleInfo = shootTogetherContent.getStyleInfo();
            if (styleInfo == null || (backImageUrl = styleInfo.getBackImageUrl()) == null) {
                backImageUrl = c569720MFzLIZJ.LIZ;
            }
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LIZLLL = backImageUrl;
            frescoLoadParams2.LJ = c569720MFzLIZJ.LIZIZ;
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), c569720MFzLIZJ.LIZIZ);
            FrescoLoadParams frescoLoadParams3 = c555440Ljf.LIZ;
            frescoLoadParams3.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams3);
        }
        DuxTextView duxTextView = this.R4;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
            StyleInfo styleInfo2 = shootTogetherContent.getStyleInfo();
            if (styleInfo2 == null || (title = styleInfo2.getTitle()) == null) {
                title = c569600MFnLJ.LIZ;
            }
            duxTextView.setText(title);
            C0MGZ c0mgzLJFF = ShootTogetherHelper.LJFF();
            if (c0mgzLJFF == null || (strLJIILL = c0mgzLJFF.LJIILL()) == null) {
                strLJIILL = "#E6FFFFFF";
            }
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIILL));
        }
        if (i == 0 || i == 2) {
            DuxTextView duxTextView2 = this.V4;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.V4;
            if (duxTextView3 != null) {
                C0MGZ c0mgzLJFF2 = ShootTogetherHelper.LJFF();
                if (c0mgzLJFF2 == null || (strLJIILIIL = c0mgzLJFF2.LJIILIIL()) == null) {
                    strLJIILIIL = "去合照";
                }
                duxTextView3.setText(strLJIILIIL);
            }
        }
        DuxTextView duxTextView4 = this.S4;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(0);
            duxTextView4.setText(str);
            C0MGZ c0mgzLJFF3 = ShootTogetherHelper.LJFF();
            if (c0mgzLJFF3 == null || (strLJIILJJIL = c0mgzLJFF3.LJIILJJIL()) == null) {
                strLJIILJJIL = "#FFFFFFFF";
            }
            duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIILJJIL));
        }
        List<CollaboratePhotosUserInfo> userInfo = shootTogetherContent.getUserInfo();
        ArrayList arrayList = null;
        if (userInfo != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : userInfo) {
                if (hashSet.add(((CollaboratePhotosUserInfo) obj2).getUid())) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                CollaboratePhotosUserInfo collaboratePhotosUserInfo = (CollaboratePhotosUserInfo) it.next();
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(collaboratePhotosUserInfo.getUid());
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "shootTogetherVH";
                userRequestParam.LJIIIIZZ = true;
                IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                if (iMUserLJIILJJIL == null) {
                    this.Y4.add(String.valueOf(collaboratePhotosUserInfo.getUid()));
                }
                arrayList.add(iMUserLJIILJJIL);
            }
        }
        o4(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0293  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r13, int r14, java.util.List r15) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C569590MFm.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    public final void r4(Message message, ShootTogetherContent shootTogetherContent, View view, Function0<Unit> function0) {
        Integer mixPhotosStatus;
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        if (shootTogetherContent != null) {
            mixPhotosStatus = shootTogetherContent.getMixPhotosStatus();
        } else {
            mixPhotosStatus = null;
        }
        if (shootTogetherHelper.LIZ(message, mixPhotosStatus)) {
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null && sessionInfo.isThreadRoot()) {
                return;
            }
            function0.invoke();
        }
    }
}
