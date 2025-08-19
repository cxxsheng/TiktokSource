package X;

import com.bytedance.aweme.open.commonbasic.IMiniGameModuleService;
import com.bytedance.bdp.app.minigame.lynx.module.MiniGameRenderBulletModule;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.11Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19512211Fl implements IMiniGameModuleService {
    @Override // com.bytedance.aweme.open.commonbasic.IMiniGameModuleService
    public final List<AppBaseModule> getExpandAppBaseModuleList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MiniGameRenderBulletModule());
        return arrayList;
    }
}
