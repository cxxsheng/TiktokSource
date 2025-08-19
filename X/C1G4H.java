package X;

import Y.ATListenerS654S0100000_50;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.widget.pagerview.CustomTagContainerView;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectProductTagContainerView;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectUserTagContainerView;
import com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4H, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G4H {
    public static final /* synthetic */ int LJFF = 0;
    public final Context LIZ;
    public final TagStickerController LIZIZ;
    public final C743150Syk LIZJ;
    public List<? extends View> LIZLLL;
    public DmtEditText LJ;

    public final void LIZ() {
        String string;
        Editable text;
        TagStickerPanel tagStickerPanelLJIJJLI = this.LIZIZ.LJIJJLI();
        DmtEditText dmtEditText = this.LJ;
        if (dmtEditText == null || (text = dmtEditText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        tagStickerPanelLJIJJLI.LJFF(string, "poi");
    }

    public final void LIZIZ(ViewGroup viewGroup, C1920900zyf configHelper) {
        int i;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(configHelper, "configHelper");
        ArrayList arrayList = new ArrayList();
        ((ArrayList) configHelper.LIZ).clear();
        Iterator<Integer> it = this.LIZJ.LIZJ.iterator();
        while (it.hasNext()) {
            C1919460zwL c1919460zwL = C1920900zyf.LIZIZ.get(Integer.valueOf(it.next().intValue()));
            if (c1919460zwL != null) {
                ((ArrayList) configHelper.LIZ).add(c1919460zwL);
            }
            if (c1919460zwL != null) {
                i = c1919460zwL.LIZ;
            } else {
                i = 1;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            CustomTagContainerView customTagContainerViewLIZ = this.LIZJ.LIZ.LIZ(this.LIZ, this.LIZIZ);
                            customTagContainerViewLIZ.setTag(R.id.bb2, "custom");
                            arrayList.add(customTagContainerViewLIZ);
                        }
                    } else {
                        SelectProductTagContainerView selectProductTagContainerView = new SelectProductTagContainerView(this.LIZ, this.LIZIZ);
                        selectProductTagContainerView.setTag(R.id.bb2, "goods");
                        arrayList.add(selectProductTagContainerView);
                    }
                } else {
                    View viewLJ = this.LIZJ.LIZ.LJ(this.LIZ, new ALambdaS930S0100000_46(this, 760), new ALambdaS934S0100000_50(this, 238), new ALambdaS881S0100000_50(this, 319), new ALambdaS986S0100000_50(this, 16), new ALambdaS934S0100000_50(this, 239));
                    DmtEditText dmtEditText = (DmtEditText) viewLJ.findViewWithTag(ProfileManager.VERSION);
                    this.LJ = dmtEditText;
                    if (dmtEditText != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtEditText, new ATListenerS654S0100000_50(this, 3));
                    }
                    viewLJ.setTag(R.id.bb2, "poi");
                    arrayList.add(viewLJ);
                }
            } else {
                C743150Syk c743150Syk = this.LIZJ;
                SelectUserTagContainerView selectUserTagContainerViewLJFF = c743150Syk.LIZ.LJFF(this.LIZ, this.LIZIZ, c743150Syk);
                selectUserTagContainerViewLJFF.setTag(R.id.bb2, "user");
                arrayList.add(selectUserTagContainerViewLJFF);
            }
        }
        this.LIZLLL = CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public C1G4H(Context context, TagStickerController tagStickerController, C743150Syk config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagStickerController, "tagStickerController");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = tagStickerController;
        this.LIZJ = config;
        this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    }
}
