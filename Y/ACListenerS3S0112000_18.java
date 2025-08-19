package Y;

import android.content.DialogInterface;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene;

/* loaded from: classes11.dex */
public class ACListenerS3S0112000_18 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public boolean z1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS3S0112000_18 aCListenerS3S0112000_18, DialogInterface dialogInterface, int i) {
        ((TemplateListScene) aCListenerS3S0112000_18.l0).LLJLIL(aCListenerS3S0112000_18.i2);
        ((TemplateListScene) aCListenerS3S0112000_18.l0).LLJJL(aCListenerS3S0112000_18.i3, aCListenerS3S0112000_18.z1);
        ((TemplateListScene) aCListenerS3S0112000_18.l0).LLJJJIL();
    }

    public static final void onClick$0(ACListenerS3S0112000_18 aCListenerS3S0112000_18, DialogInterface dialogInterface, int i) {
        TemplateScene templateScene = (TemplateScene) aCListenerS3S0112000_18.l0;
        templateScene.LLJLLIL(templateScene.u.getFirst().intValue(), ((TemplateScene) aCListenerS3S0112000_18.l0).u.getSecond().intValue());
        TemplateScene.LLJLIL((TemplateScene) aCListenerS3S0112000_18.l0, aCListenerS3S0112000_18.i2, aCListenerS3S0112000_18.i3, aCListenerS3S0112000_18.z1, false, null, false, 56);
    }

    public ACListenerS3S0112000_18(Object obj, int i, int i2, boolean z, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i2 = i;
        this.i3 = i2;
        this.z1 = z;
    }
}
