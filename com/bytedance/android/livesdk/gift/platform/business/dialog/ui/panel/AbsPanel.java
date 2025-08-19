package com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import java.util.ArrayList;

/* loaded from: classes27.dex */
public abstract class AbsPanel<T> {
    public final int LIZ;
    public ArrayList<PluginInfo> LIZIZ;
    public String LIZJ;
    public boolean LJ;
    public long LJI;
    public final T LJII;
    public GiftPanelSelectType LIZLLL = GiftPanelSelectType.IDLE;
    public GiftPanelIconSource LJFF = GiftPanelIconSource.GIFT_LIST;

    public enum GiftPanelIconSource {
        GIFT_LIST,
        DIY_CARD
    }

    public enum GiftPanelSelectType {
        IDLE,
        NORMAL_SELECTED,
        LOCATED,
        DEFAULT_SELECTED,
        JUST_SELECTED
    }

    public abstract String LIZ();

    public IImageModel LIZIZ() {
        return null;
    }

    public abstract long LIZJ();

    public abstract IImageModel LIZLLL();

    public IImageModel LJ() {
        return null;
    }

    public abstract String LJFF();

    public IImageModel LJI() {
        return null;
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public final boolean LJII() {
        if (this.LIZLLL != GiftPanelSelectType.IDLE) {
            return true;
        }
        return false;
    }

    public AbsPanel(int i, T t2) {
        this.LIZ = i;
        this.LJII = t2;
    }
}
