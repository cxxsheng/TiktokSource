package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.HotMsgType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.MatchLogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616310s3O implements InterfaceC1606790ro2 {
    public final /* synthetic */ GroupMsgView LIZ;
    public final /* synthetic */ IImageModel LIZIZ;

    @Override // X.InterfaceC1606790ro2
    public final void LIZ(Bitmap bitmap) {
        int iFloatValue;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C1616160s39.LIZ("GroupMsgView bg image load SUCCESS.");
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
        NinePatchDrawable ninePatchDrawableLJI = LiveImageUtils.LJI(bitmapCopy, this.LIZ.getResources().getDisplayMetrics().density / 3.0f, false, false);
        GroupMsgView groupMsgView = this.LIZ;
        HSImageView hSImageView = groupMsgView.d;
        if (hSImageView != null) {
            Float fLIZLLL = groupMsgView.LIZLLL();
            if (fLIZLLL != null) {
                iFloatValue = (int) fLIZLLL.floatValue();
            } else {
                iFloatValue = 1;
            }
            C653730Pdo.LIZ(hSImageView, iFloatValue);
        }
        if (ninePatchDrawableLJI != null) {
            C1621630sBy.LJJIJIIJI(this.LIZ.d, ninePatchDrawableLJI);
        } else {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.LIZ.getResources(), bitmapCopy);
            bitmapDrawable.setAntiAlias(true);
            C1621630sBy.LJJIJIIJI(this.LIZ.d, bitmapDrawable);
        }
        Boolean bool = MatchLogHelper.LIZ;
        MatchLogHelper.LIZJ(HotMsgType.ConfrontMsg, 0, String.valueOf(this.LIZ.x));
        this.LIZ.LJI();
    }

    @Override // X.InterfaceC1606790ro2
    public final void onFail(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (C902550ZMc.LIZ.getValue().intValue() > 1) {
            Integer num = this.LIZ.y;
            Intrinsics.checkNotNullExpressionValue(num, "access$getTryTimes$p(...)");
            int iIntValue = num.intValue();
            int i = this.LIZ.x;
            if (1 <= i && i < iIntValue) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupMsgView image load FAILED.bg load failed.  Now retry !!  Exception is ");
                sb.append(e.getMessage());
                sb.append('.');
                C1616160s39.LIZIZ(StringBuilderCache.release(sb));
                Boolean bool = MatchLogHelper.LIZ;
                MatchLogHelper.LIZIZ(HotMsgType.ConfrontMsg, 0, String.valueOf(this.LIZ.x), e.toString());
                GroupMsgView groupMsgView = this.LIZ;
                groupMsgView.x++;
                IImageModel iImageModel = this.LIZIZ;
                LiveImageUtils.LJIJI(groupMsgView.d, iImageModel, C1639130seC.LIZ(C1621630sBy.LJI()), new C1616310s3O(groupMsgView, iImageModel));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GroupMsgView image load FAILED.  That's all. exception is ");
        sb2.append(e.getMessage());
        C1616160s39.LIZIZ(StringBuilderCache.release(sb2));
        Boolean bool2 = MatchLogHelper.LIZ;
        MatchLogHelper.LIZIZ(HotMsgType.ConfrontMsg, 0, String.valueOf(this.LIZ.x), e.toString());
        GroupMsgView groupMsgView2 = this.LIZ;
        groupMsgView2.f6655J = Boolean.FALSE;
        InterfaceC1616530s3k interfaceC1616530s3k = groupMsgView2.l;
        if (interfaceC1616530s3k == null) {
            return;
        }
        interfaceC1616530s3k.LIZ();
    }

    public C1616310s3O(GroupMsgView groupMsgView, IImageModel iImageModel) {
        this.LIZ = groupMsgView;
        this.LIZIZ = iImageModel;
    }
}
